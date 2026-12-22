package ma.gestion.gestiondeprojetagile.aop.support;

import ma.gestion.gestiondeprojetagile.aop.AopProperties;
import org.springframework.stereotype.Component;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Method;
import java.lang.reflect.RecordComponent;
import java.util.Arrays;
import java.util.Locale;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Transforme les arguments d'un appel en texte lisible pour les logs et l'audit.
 * Les champs sensibles (mot de passe, token...) sont masqués : la liste vient de la configuration.
 */
@Component
public class ArgumentFormatter {

    private static final String MASK = "***";
    private static final int MAX_VALUE_LENGTH = 200;

    private final Set<String> sensitiveFields;

    public ArgumentFormatter(AopProperties properties) {
        this.sensitiveFields = properties.getSensitiveFields().stream()
                .map(f -> f.toLowerCase(Locale.ROOT))
                .collect(Collectors.toSet());
    }

    public String format(Object[] args) {
        if (args == null || args.length == 0) {
            return "";
        }
        return Arrays.stream(args).map(this::formatOne).collect(Collectors.joining(", "));
    }

    private String formatOne(Object arg) {
        if (arg == null) {
            return "null";
        }
        if (arg.getClass().isRecord()) {
            return formatRecord(arg);
        }
        return abbreviate(String.valueOf(arg));
    }

    // Les DTO du projet sont des records : on affiche champ par champ pour pouvoir masquer les secrets
    private String formatRecord(Object record) {
        String fields = Arrays.stream(record.getClass().getRecordComponents())
                .map(c -> c.getName() + "=" + (isSensitive(c) ? MASK : abbreviate(String.valueOf(read(c, record)))))
                .collect(Collectors.joining(", "));
        return record.getClass().getSimpleName() + "(" + fields + ")";
    }

    private boolean isSensitive(RecordComponent component) {
        return sensitiveFields.contains(component.getName().toLowerCase(Locale.ROOT));
    }

    private Object read(RecordComponent component, Object record) {
        Method accessor = component.getAccessor();
        ReflectionUtils.makeAccessible(accessor);
        return ReflectionUtils.invokeMethod(accessor, record);
    }

    private String abbreviate(String value) {
        return value.length() <= MAX_VALUE_LENGTH ? value : value.substring(0, MAX_VALUE_LENGTH) + "...";
    }
}