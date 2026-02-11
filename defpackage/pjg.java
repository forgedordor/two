package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class pjg {
    public static final hpt a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0032, code lost:
    
        if ((r1 instanceof defpackage.hpt) == false) goto L7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0034, code lost:
    
        r1 = (defpackage.hpt) r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002c, code lost:
    
        r1 = r1.invoke(null, null);
     */
    static {
        Object objA;
        try {
            ClassLoader classLoader = pjb.class.getClassLoader();
            classLoader.getClass();
            Method method = classLoader.loadClass("androidx.compose.ui.platform.AndroidCompositionLocals_androidKt").getMethod("getLocalSavedStateRegistryOwner", null);
            Annotation[] annotations = method.getAnnotations();
            annotations.getClass();
            int length = annotations.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                } else if (annotations[i] instanceof fcsv) {
                    break;
                } else {
                    i++;
                }
            }
            objA = null;
        } catch (Throwable th) {
            objA = fctl.a(th);
        }
        hpt hsgVar = (hpt) (true != (objA instanceof fctj) ? objA : null);
        if (hsgVar == null) {
            hsgVar = new hsg(new fdae() { // from class: pjf
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    hpt hptVar = pjg.a;
                    throw new IllegalStateException("CompositionLocal LocalSavedStateRegistryOwner not present");
                }
            });
        }
        a = hsgVar;
    }
}
