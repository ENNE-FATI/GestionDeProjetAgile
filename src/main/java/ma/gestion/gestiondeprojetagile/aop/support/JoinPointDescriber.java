package ma.gestion.gestiondeprojetagile.aop.support;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.aop.support.AopUtils;
import org.springframework.util.ClassUtils;

import java.lang.reflect.Method;

/** Utilitaire partagé par tous les aspects pour nommer l'appel intercepté. */
public final class JoinPointDescriber {

    private JoinPointDescriber() {}

    // Classe réelle (et non le proxy CGLIB)
    public static Class<?> targetClass(JoinPoint jp) {
        return ClassUtils.getUserClass(jp.getTarget());
    }

    // Exemple : "EpicServiceImpl.create"
    public static String describe(JoinPoint jp) {
        return targetClass(jp).getSimpleName() + "." + jp.getSignature().getName();
    }

    // Méthode réellement exécutée sur la classe cible (là où se trouvent les annotations)
    public static Method method(JoinPoint jp) {
        Method declared = ((MethodSignature) jp.getSignature()).getMethod();
        return AopUtils.getMostSpecificMethod(declared, targetClass(jp));
    }
}