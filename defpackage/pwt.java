package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import androidx.window.extensions.WindowExtensionsProvider;
import androidx.window.extensions.layout.WindowLayoutComponent;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class pwt {
    public final ClassLoader a;
    public final prm b;
    public final prg c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public pwt(ClassLoader classLoader, prm prmVar) {
        this.a = classLoader;
        this.b = prmVar;
        this.c = new prg(classLoader);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean f() {
        return pyz.a("WindowLayoutComponent#addWindowLayoutInfoListener(" + Activity.class.getName() + ", java.util.function.Consumer) is not valid", new fdae() { // from class: pwr
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() throws NoSuchMethodException, ClassNotFoundException, SecurityException {
                pwt pwtVar = this.a;
                Class clsA = pwtVar.b.a();
                boolean z = false;
                if (clsA != null) {
                    Class clsD = pwtVar.d();
                    Method method = clsD.getMethod("addWindowLayoutInfoListener", Activity.class, clsA);
                    Method method2 = clsD.getMethod("removeWindowLayoutInfoListener", clsA);
                    method.getClass();
                    if (pyz.f(method)) {
                        method2.getClass();
                        if (pyz.f(method2)) {
                            z = true;
                        }
                    }
                }
                return Boolean.valueOf(z);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final WindowLayoutComponent a() {
        if (this.c.b() && pyz.a("WindowExtensions#getWindowLayoutComponent is not valid", new fdae() { // from class: pwm
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() throws NoSuchMethodException, SecurityException, ClassNotFoundException {
                pwt pwtVar = this.a;
                Method method = pwtVar.c.a().getMethod("getWindowLayoutComponent", null);
                Class clsD = pwtVar.d();
                method.getClass();
                boolean z = false;
                if (pyz.f(method) && pyz.c(method, clsD)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        }) && pyz.a("FoldingFeature class is not valid", new fdae() { // from class: pwn
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() throws NoSuchMethodException, ClassNotFoundException, SecurityException {
                Class<?> clsLoadClass = this.a.a.loadClass("androidx.window.extensions.layout.FoldingFeature");
                clsLoadClass.getClass();
                Method method = clsLoadClass.getMethod("getBounds", null);
                Method method2 = clsLoadClass.getMethod("getType", null);
                Method method3 = clsLoadClass.getMethod("getState", null);
                method.getClass();
                int i = fdcj.a;
                boolean z = false;
                if (pyz.g(method, new fdbi(Rect.class)) && pyz.f(method)) {
                    method2.getClass();
                    if (pyz.g(method2, new fdbi(Integer.TYPE)) && pyz.f(method2)) {
                        method3.getClass();
                        if (pyz.g(method3, new fdbi(Integer.TYPE)) && pyz.f(method3)) {
                            z = true;
                        }
                    }
                }
                return Boolean.valueOf(z);
            }
        })) {
            int i = prn.a;
            int iA = prn.a();
            if (iA <= 0) {
                return null;
            }
            boolean zE = true;
            if (iA == 1) {
                zE = f();
            } else if (iA < 5) {
                zE = e();
            } else if (!e() || !pyz.a("DisplayFoldFeature is not valid", new fdae() { // from class: pwp
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                /* JADX WARN: Removed duplicated region for block: B:15:0x005b  */
                @Override // defpackage.fdae
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invoke() throws NoSuchMethodException, ClassNotFoundException, SecurityException {
                    Class clsB = this.a.b();
                    Method method = clsB.getMethod("getType", null);
                    boolean z = true;
                    Method method2 = clsB.getMethod("hasProperty", Integer.TYPE);
                    Method method3 = clsB.getMethod("hasProperties", int[].class);
                    method.getClass();
                    if (pyz.f(method) && pyz.c(method, Integer.TYPE)) {
                        method2.getClass();
                        if (pyz.f(method2) && pyz.c(method2, Boolean.TYPE)) {
                            method3.getClass();
                            if (!pyz.f(method3) || !pyz.c(method3, Boolean.TYPE)) {
                            }
                        }
                    } else {
                        z = false;
                    }
                    return Boolean.valueOf(z);
                }
            }) || !pyz.a("SupportedWindowFeatures is not valid", new fdae() { // from class: pwo
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() throws NoSuchMethodException, SecurityException {
                    pwt pwtVar = this.a;
                    Method method = pwtVar.c().getMethod("getDisplayFoldFeatures", null);
                    Type genericReturnType = method.getGenericReturnType();
                    genericReturnType.getClass();
                    boolean z = false;
                    Type type = ((ParameterizedType) genericReturnType).getActualTypeArguments()[0];
                    type.getClass();
                    Class cls = (Class) type;
                    method.getClass();
                    if (pyz.f(method) && pyz.c(method, List.class) && fdbq.f(cls, pwtVar.b())) {
                        z = true;
                    }
                    return Boolean.valueOf(z);
                }
            }) || !pyz.a("WindowLayoutComponent#getSupportedWindowFeatures is not valid", new fdae() { // from class: pwq
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() throws NoSuchMethodException, SecurityException {
                    pwt pwtVar = this.a;
                    Method method = pwtVar.d().getMethod("getSupportedWindowFeatures", null);
                    method.getClass();
                    boolean z = false;
                    if (pyz.f(method) && pyz.c(method, pwtVar.c())) {
                        z = true;
                    }
                    return Boolean.valueOf(z);
                }
            })) {
                zE = false;
            }
            if (zE) {
                try {
                    return WindowExtensionsProvider.getWindowExtensions().getWindowLayoutComponent();
                } catch (UnsupportedOperationException unused) {
                }
            }
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Class b() throws ClassNotFoundException {
        Class<?> clsLoadClass = this.a.loadClass("androidx.window.extensions.layout.DisplayFoldFeature");
        clsLoadClass.getClass();
        return clsLoadClass;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Class c() throws ClassNotFoundException {
        Class<?> clsLoadClass = this.a.loadClass("androidx.window.extensions.layout.SupportedWindowFeatures");
        clsLoadClass.getClass();
        return clsLoadClass;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Class d() throws ClassNotFoundException {
        Class<?> clsLoadClass = this.a.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
        clsLoadClass.getClass();
        return clsLoadClass;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean e() {
        if (!f()) {
            return false;
        }
        StringBuilder sb = new StringBuilder("WindowLayoutComponent#addWindowLayoutInfoListener(");
        sb.append(Context.class.getName());
        sb.append(", androidx.window.extensions.core.util.function.Consumer) is not valid");
        return pyz.a(sb.toString(), new fdae() { // from class: pws
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() throws NoSuchMethodException, ClassNotFoundException, SecurityException {
                Class clsD = this.a.d();
                boolean z = false;
                Method method = clsD.getMethod("addWindowLayoutInfoListener", Context.class, prn$$ExternalSyntheticApiModelOutline0.m$4());
                Method method2 = clsD.getMethod("removeWindowLayoutInfoListener", prn$$ExternalSyntheticApiModelOutline0.m$4());
                method.getClass();
                if (pyz.f(method)) {
                    method2.getClass();
                    if (pyz.f(method2)) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            }
        });
    }
}
