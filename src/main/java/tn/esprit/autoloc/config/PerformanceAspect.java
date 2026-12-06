package tn.esprit.autoloc.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class PerformanceAspect {

    @Around("execution(* tn.esprit.autolocapi.service.*.*(..))")
    public Object measureExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        String methodName = joinPoint.getSignature().getName();

        long start = System.currentTimeMillis();

        Object result = joinPoint.proceed();   // exécute la vraie méthode

        long duration = System.currentTimeMillis() - start;

        log.info("Méthode : {} - Temps d'exécution : {} ms", methodName, duration);

        if (duration > 1000) {
            log.warn("ATTENTION : la méthode {} est lente ({} ms > 1000 ms)", methodName, duration);
        }

        return result;   // on retourne le résultat de la méthode interceptée
    }
}