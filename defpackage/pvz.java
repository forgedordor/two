package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.IBinder;
import androidx.window.extensions.WindowExtensions;
import androidx.window.extensions.embedding.ActivityEmbeddingComponent;
import androidx.window.extensions.layout.WindowLayoutInfo;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class pvz {
    public final prm a;
    public final prg b;
    private final ClassLoader c;
    private final WindowExtensions d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public pvz(ClassLoader classLoader, prm prmVar, WindowExtensions windowExtensions) {
        this.c = classLoader;
        this.a = prmVar;
        this.d = windowExtensions;
        this.b = new prg(classLoader);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ActivityEmbeddingComponent a() {
        if (this.b.b() && pyz.a("WindowExtensions#getActivityEmbeddingComponent is not valid", new fdae() { // from class: pvt
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() throws NoSuchMethodException, SecurityException, ClassNotFoundException {
                pvz pvzVar = this.a;
                Method method = pvzVar.b.a().getMethod("getActivityEmbeddingComponent", null);
                Class clsB = pvzVar.b();
                method.getClass();
                boolean z = false;
                if (pyz.f(method) && pyz.c(method, clsB)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        })) {
            int i = new prh().a;
            boolean zH = true;
            if (i == 1) {
                zH = c();
            } else if (i == 2) {
                zH = d();
            } else if (i >= 3 && i < 5) {
                zH = e();
            } else if (i == 5) {
                zH = f();
            } else if (i == 6) {
                zH = g();
            } else if (i == 7) {
                zH = h();
            } else if (i < 8 || !h() || !pyz.a("Class EmbeddingConfiguration.Builder is not valid", new fdae() { // from class: pub
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() throws NoSuchMethodException, SecurityException {
                    Method method = pth.class.getMethod("a", Boolean.TYPE);
                    method.getClass();
                    return Boolean.valueOf(pyz.f(method) && pyz.c(method, pth.class));
                }
            })) {
                zH = false;
            }
            if (zH) {
                try {
                    return this.d.getActivityEmbeddingComponent();
                } catch (UnsupportedOperationException unused) {
                }
            }
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Class b() throws ClassNotFoundException {
        Class<?> clsLoadClass = this.c.loadClass("androidx.window.extensions.embedding.ActivityEmbeddingComponent");
        clsLoadClass.getClass();
        return clsLoadClass;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean c() {
        return pyz.a("ActivityEmbeddingComponent#setEmbeddingRules is not valid", new fdae() { // from class: pvp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() throws NoSuchMethodException, SecurityException {
                Method method = this.a.b().getMethod("setEmbeddingRules", Set.class);
                method.getClass();
                return Boolean.valueOf(pyz.f(method));
            }
        }) && pyz.a("ActivityEmbeddingComponent#isActivityEmbedded is not valid", new fdae() { // from class: pvd
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() throws NoSuchMethodException, SecurityException {
                Method method = this.a.b().getMethod("isActivityEmbedded", Activity.class);
                method.getClass();
                return Boolean.valueOf(pyz.f(method) && pyz.c(method, Boolean.TYPE));
            }
        }) && pyz.a("ActivityEmbeddingComponent#setSplitInfoCallback is not valid", new fdae() { // from class: pvf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() throws NoSuchMethodException, SecurityException {
                pvz pvzVar = this.a;
                Class clsA = pvzVar.a.a();
                boolean zF = false;
                if (clsA != null) {
                    Method method = pvzVar.b().getMethod("setSplitInfoCallback", clsA);
                    method.getClass();
                    zF = pyz.f(method);
                }
                return Boolean.valueOf(zF);
            }
        }) && pyz.a("SplitRule#getSplitRatio is not valid", new fdae() { // from class: pvc
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() throws NoSuchMethodException, SecurityException {
                Method method = prn$$ExternalSyntheticApiModelOutline0.m$27().getMethod("getSplitRatio", null);
                method.getClass();
                boolean z = false;
                if (pyz.f(method) && pyz.c(method, Float.TYPE)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        }) && pyz.a("SplitRule#getLayoutDirection is not valid", new fdae() { // from class: pvn
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() throws NoSuchMethodException, SecurityException {
                Method method = prn$$ExternalSyntheticApiModelOutline0.m$27().getMethod("getLayoutDirection", null);
                method.getClass();
                boolean z = false;
                if (pyz.f(method) && pyz.c(method, Integer.TYPE)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        }) && pyz.a("Class ActivityRule is not valid", new fdae() { // from class: pue
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() throws NoSuchMethodException, SecurityException {
                Method method = prn$$ExternalSyntheticApiModelOutline0.m$8().getMethod("shouldAlwaysExpand", null);
                method.getClass();
                boolean z = false;
                if (pyz.f(method) && pyz.c(method, Boolean.TYPE)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        }) && pyz.a("Class ActivityRule.Builder is not valid", new fdae() { // from class: put
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() throws NoSuchMethodException, SecurityException {
                Method method = prn$$ExternalSyntheticApiModelOutline0.m$18().getMethod("setShouldAlwaysExpand", Boolean.TYPE);
                method.getClass();
                return Boolean.valueOf(pyz.f(method) && pyz.c(method, prn$$ExternalSyntheticApiModelOutline0.m$18()));
            }
        }) && pyz.a("Class SplitInfo is not valid", new fdae() { // from class: puk
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() throws NoSuchMethodException, SecurityException {
                Class clsM$6 = prn$$ExternalSyntheticApiModelOutline0.m$6();
                Method method = clsM$6.getMethod("getPrimaryActivityStack", null);
                Method method2 = clsM$6.getMethod("getSecondaryActivityStack", null);
                Method method3 = clsM$6.getMethod("getSplitRatio", null);
                method.getClass();
                boolean z = false;
                if (pyz.f(method) && pyz.c(method, prn$$ExternalSyntheticApiModelOutline0.m$13())) {
                    method2.getClass();
                    if (pyz.f(method2) && pyz.c(method2, prn$$ExternalSyntheticApiModelOutline0.m$13())) {
                        method3.getClass();
                        if (pyz.f(method3) && pyz.c(method3, Float.TYPE)) {
                            z = true;
                        }
                    }
                }
                return Boolean.valueOf(z);
            }
        }) && pyz.a("Class SplitPairRule is not valid", new fdae() { // from class: pvv
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() throws NoSuchMethodException, SecurityException {
                Class clsM$30 = prn$$ExternalSyntheticApiModelOutline0.m$30();
                Method method = clsM$30.getMethod("getFinishPrimaryWithSecondary", null);
                Method method2 = clsM$30.getMethod("getFinishSecondaryWithPrimary", null);
                Method method3 = clsM$30.getMethod("shouldClearTop", null);
                method.getClass();
                boolean z = false;
                if (pyz.f(method) && pyz.c(method, Integer.TYPE)) {
                    method2.getClass();
                    if (pyz.f(method2) && pyz.c(method2, Integer.TYPE)) {
                        method3.getClass();
                        if (pyz.f(method3) && pyz.c(method3, Boolean.TYPE)) {
                            z = true;
                        }
                    }
                }
                return Boolean.valueOf(z);
            }
        }) && pyz.a("Class SplitPairRule.Builder is not valid", new fdae() { // from class: ptx
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Removed duplicated region for block: B:11:0x0045  */
            @Override // defpackage.fdae
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invoke() throws NoSuchMethodException, SecurityException {
                boolean z = true;
                Class<?>[] clsArr = {Float.TYPE};
                Class clsM$2 = prn$$ExternalSyntheticApiModelOutline0.m$2();
                Method method = clsM$2.getMethod("setSplitRatio", clsArr);
                Method method2 = clsM$2.getMethod("setLayoutDirection", Integer.TYPE);
                method.getClass();
                if (pyz.f(method) && pyz.c(method, prn$$ExternalSyntheticApiModelOutline0.m$2())) {
                    method2.getClass();
                    if (!pyz.f(method2) || !pyz.c(method2, prn$$ExternalSyntheticApiModelOutline0.m$2())) {
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        }) && pyz.a("Class SplitPlaceholderRule is not valid", new fdae() { // from class: pvh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() throws NoSuchMethodException, SecurityException {
                Class clsM$9 = prn$$ExternalSyntheticApiModelOutline0.m$9();
                Method method = clsM$9.getMethod("getPlaceholderIntent", null);
                Method method2 = clsM$9.getMethod("isSticky", null);
                Method method3 = clsM$9.getMethod("getFinishPrimaryWithSecondary", null);
                method.getClass();
                boolean z = false;
                if (pyz.f(method) && pyz.c(method, Intent.class)) {
                    method2.getClass();
                    if (pyz.f(method2) && pyz.c(method2, Boolean.TYPE)) {
                        method3.getClass();
                        if (pyz.f(method3) && pyz.c(method3, Integer.TYPE)) {
                            z = true;
                        }
                    }
                }
                return Boolean.valueOf(z);
            }
        }) && pyz.a("Class SplitPlaceholderRule.Builder is not valid", new fdae() { // from class: puh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Removed duplicated region for block: B:19:0x0083  */
            @Override // defpackage.fdae
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invoke() throws NoSuchMethodException, SecurityException {
                boolean z = true;
                Class<?>[] clsArr = {Float.TYPE};
                Class clsM$10 = prn$$ExternalSyntheticApiModelOutline0.m$10();
                Method method = clsM$10.getMethod("setSplitRatio", clsArr);
                Method method2 = clsM$10.getMethod("setLayoutDirection", Integer.TYPE);
                Method method3 = clsM$10.getMethod("setSticky", Boolean.TYPE);
                Method method4 = clsM$10.getMethod("setFinishPrimaryWithSecondary", Integer.TYPE);
                method.getClass();
                if (pyz.f(method) && pyz.c(method, prn$$ExternalSyntheticApiModelOutline0.m$10())) {
                    method2.getClass();
                    if (pyz.f(method2) && pyz.c(method2, prn$$ExternalSyntheticApiModelOutline0.m$10())) {
                        method3.getClass();
                        if (pyz.f(method3) && pyz.c(method3, prn$$ExternalSyntheticApiModelOutline0.m$10())) {
                            method4.getClass();
                            if (!pyz.f(method4) || !pyz.c(method4, prn$$ExternalSyntheticApiModelOutline0.m$10())) {
                            }
                        }
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean d() {
        return c() && pyz.a("ActivityEmbeddingComponent#setSplitInfoCallback is not valid", new fdae() { // from class: pvg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() throws NoSuchMethodException, SecurityException {
                Method method = this.a.b().getMethod("setSplitInfoCallback", prn$$ExternalSyntheticApiModelOutline0.m$4());
                method.getClass();
                return Boolean.valueOf(pyz.f(method));
            }
        }) && pyz.a("ActivityEmbeddingComponent#clearSplitInfoCallback is not valid", new fdae() { // from class: puo
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() throws NoSuchMethodException, SecurityException {
                Method method = this.a.b().getMethod("clearSplitInfoCallback", null);
                method.getClass();
                return Boolean.valueOf(pyz.f(method));
            }
        }) && pyz.a("ActivityEmbeddingComponent#setSplitAttributesCalculator is not valid", new fdae() { // from class: pvr
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0034  */
            @Override // defpackage.fdae
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invoke() throws NoSuchMethodException, SecurityException {
                boolean z;
                Class<?> clsM$29 = prn$$ExternalSyntheticApiModelOutline0.m$29();
                pvz pvzVar = this.a;
                Method method = pvzVar.b().getMethod("setSplitAttributesCalculator", clsM$29);
                Method method2 = pvzVar.b().getMethod("clearSplitAttributesCalculator", null);
                method.getClass();
                if (pyz.f(method)) {
                    method2.getClass();
                    z = pyz.f(method2);
                }
                return Boolean.valueOf(z);
            }
        }) && pyz.a("SplitInfo#getSplitAttributes is not valid", new fdae() { // from class: pvw
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() throws NoSuchMethodException, SecurityException {
                Method method = prn$$ExternalSyntheticApiModelOutline0.m$6().getMethod("getSplitAttributes", null);
                method.getClass();
                boolean z = false;
                if (pyz.f(method) && pyz.c(method, prn$$ExternalSyntheticApiModelOutline0.m$3())) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        }) && pyz.a("SplitPlaceholderRule#getFinishPrimaryWithPlaceholder is not valid", new fdae() { // from class: pug
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() throws NoSuchMethodException, SecurityException {
                Method method = prn$$ExternalSyntheticApiModelOutline0.m$9().getMethod("getFinishPrimaryWithPlaceholder", null);
                method.getClass();
                boolean z = false;
                if (pyz.f(method) && pyz.c(method, Integer.TYPE)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        }) && pyz.a("SplitRule#getDefaultSplitAttributes is not valid", new fdae() { // from class: pve
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() throws NoSuchMethodException, SecurityException {
                Method method = prn$$ExternalSyntheticApiModelOutline0.m$27().getMethod("getDefaultSplitAttributes", null);
                method.getClass();
                boolean z = false;
                if (pyz.f(method) && pyz.c(method, prn$$ExternalSyntheticApiModelOutline0.m$3())) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        }) && pyz.a("Class ActivityRule.Builder is not valid", new fdae() { // from class: pux
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() throws NoSuchMethodException, SecurityException {
                boolean z = false;
                Class<?>[] clsArr = {prn$$ExternalSyntheticApiModelOutline0.m$1(), prn$$ExternalSyntheticApiModelOutline0.m$1()};
                Class clsM$18 = prn$$ExternalSyntheticApiModelOutline0.m$18();
                Constructor declaredConstructor = clsM$18.getDeclaredConstructor(clsArr);
                Method method = clsM$18.getMethod("setTag", String.class);
                declaredConstructor.getClass();
                if (pyz.d(declaredConstructor)) {
                    method.getClass();
                    if (pyz.f(method) && pyz.c(method, prn$$ExternalSyntheticApiModelOutline0.m$18())) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            }
        }) && pyz.a("Class EmbeddingRule is not valid", new fdae() { // from class: pud
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() throws NoSuchMethodException, SecurityException {
                Method method = ptk.class.getMethod("a", null);
                method.getClass();
                boolean z = false;
                if (pyz.f(method) && pyz.c(method, String.class)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        }) && pyz.a("Class SplitAttributes is not valid", new fdae() { // from class: pva
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Removed duplicated region for block: B:15:0x0068  */
            @Override // defpackage.fdae
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invoke() throws NoSuchMethodException, SecurityException {
                Class clsM$3 = prn$$ExternalSyntheticApiModelOutline0.m$3();
                Method method = clsM$3.getMethod("getLayoutDirection", null);
                Method method2 = clsM$3.getMethod("getSplitType", null);
                boolean z = true;
                Class<?>[] clsArr = {prn$$ExternalSyntheticApiModelOutline0.m$23()};
                Class clsM$17 = prn$$ExternalSyntheticApiModelOutline0.m$17();
                Method method3 = clsM$17.getMethod("setSplitType", clsArr);
                Method method4 = clsM$17.getMethod("setLayoutDirection", Integer.TYPE);
                method.getClass();
                if (pyz.f(method) && pyz.c(method, Integer.TYPE)) {
                    method2.getClass();
                    if (pyz.f(method2) && pyz.c(method2, prn$$ExternalSyntheticApiModelOutline0.m$23())) {
                        method3.getClass();
                        if (pyz.f(method3)) {
                            method4.getClass();
                            if (!pyz.f(method4)) {
                            }
                        }
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        }) && pyz.a("Class SplitAttributesCalculatorParams is not valid", new fdae() { // from class: pum
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() throws NoSuchMethodException, SecurityException {
                Class clsM$15 = prn$$ExternalSyntheticApiModelOutline0.m$15();
                Method method = clsM$15.getMethod("getParentWindowMetrics", null);
                Method method2 = clsM$15.getMethod("getParentConfiguration", null);
                Method method3 = clsM$15.getMethod("getDefaultSplitAttributes", null);
                Method method4 = clsM$15.getMethod("areDefaultConstraintsSatisfied", null);
                Method method5 = clsM$15.getMethod("getParentWindowLayoutInfo", null);
                Method method6 = clsM$15.getMethod("getSplitRuleTag", null);
                method.getClass();
                boolean z = false;
                if (pyz.f(method) && pyz.c(method, jzi$$ExternalSyntheticApiModelOutline5.m567m())) {
                    method2.getClass();
                    if (pyz.f(method2) && pyz.c(method2, Configuration.class)) {
                        method3.getClass();
                        if (pyz.f(method3) && pyz.c(method3, prn$$ExternalSyntheticApiModelOutline0.m$3())) {
                            method4.getClass();
                            if (pyz.f(method4) && pyz.c(method4, Boolean.TYPE)) {
                                method5.getClass();
                                if (pyz.f(method5) && pyz.c(method5, WindowLayoutInfo.class)) {
                                    method6.getClass();
                                    if (pyz.f(method6) && pyz.c(method6, String.class)) {
                                        z = true;
                                    }
                                }
                            }
                        }
                    }
                }
                return Boolean.valueOf(z);
            }
        }) && pyz.a("Class SplitAttributes.SplitType is not valid", new fdae() { // from class: pvb
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Removed duplicated region for block: B:21:0x008e  */
            @Override // defpackage.fdae
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invoke() throws NoSuchMethodException, SecurityException {
                boolean z = true;
                Class<?>[] clsArr = {Float.TYPE};
                Class clsM$24 = prn$$ExternalSyntheticApiModelOutline0.m$24();
                Constructor declaredConstructor = clsM$24.getDeclaredConstructor(clsArr);
                Method method = clsM$24.getMethod("getRatio", null);
                Method method2 = clsM$24.getMethod("splitEqually", null);
                Class<?>[] clsArr2 = {prn$$ExternalSyntheticApiModelOutline0.m$23()};
                Class clsM$25 = prn$$ExternalSyntheticApiModelOutline0.m$25();
                Constructor declaredConstructor2 = clsM$25.getDeclaredConstructor(clsArr2);
                Method method3 = clsM$25.getMethod("getFallbackSplitType", null);
                Constructor declaredConstructor3 = prn$$ExternalSyntheticApiModelOutline0.m$26().getDeclaredConstructor(null);
                declaredConstructor.getClass();
                if (pyz.d(declaredConstructor)) {
                    method.getClass();
                    if (pyz.f(method) && pyz.c(method, Float.TYPE)) {
                        declaredConstructor2.getClass();
                        if (pyz.d(declaredConstructor2)) {
                            method2.getClass();
                            if (pyz.f(method2) && pyz.c(method2, prn$$ExternalSyntheticApiModelOutline0.m$24())) {
                                method3.getClass();
                                if (pyz.f(method3) && pyz.c(method3, prn$$ExternalSyntheticApiModelOutline0.m$23())) {
                                    declaredConstructor3.getClass();
                                    if (!pyz.d(declaredConstructor3)) {
                                    }
                                }
                            }
                        }
                    } else {
                        z = false;
                    }
                }
                return Boolean.valueOf(z);
            }
        }) && pyz.a("Class SplitPairRule.Builder is not valid", new fdae() { // from class: ptw
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() throws NoSuchMethodException, SecurityException {
                boolean z = false;
                Class<?>[] clsArr = {prn$$ExternalSyntheticApiModelOutline0.m$1(), prn$$ExternalSyntheticApiModelOutline0.m$1(), prn$$ExternalSyntheticApiModelOutline0.m$1()};
                Class clsM$2 = prn$$ExternalSyntheticApiModelOutline0.m$2();
                Constructor declaredConstructor = clsM$2.getDeclaredConstructor(clsArr);
                Method method = clsM$2.getMethod("setDefaultSplitAttributes", prn$$ExternalSyntheticApiModelOutline0.m$3());
                Method method2 = clsM$2.getMethod("setTag", String.class);
                declaredConstructor.getClass();
                if (pyz.d(declaredConstructor)) {
                    method.getClass();
                    if (pyz.f(method) && pyz.c(method, prn$$ExternalSyntheticApiModelOutline0.m$2())) {
                        method2.getClass();
                        if (pyz.f(method2) && pyz.c(method2, prn$$ExternalSyntheticApiModelOutline0.m$2())) {
                            z = true;
                        }
                    }
                }
                return Boolean.valueOf(z);
            }
        }) && pyz.a("Class SplitPlaceholderRule.Builder is not valid", new fdae() { // from class: pvl
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() throws NoSuchMethodException, SecurityException {
                boolean z = false;
                Class<?>[] clsArr = {Intent.class, prn$$ExternalSyntheticApiModelOutline0.m$1(), prn$$ExternalSyntheticApiModelOutline0.m$1(), prn$$ExternalSyntheticApiModelOutline0.m$1()};
                Class clsM$10 = prn$$ExternalSyntheticApiModelOutline0.m$10();
                Constructor declaredConstructor = clsM$10.getDeclaredConstructor(clsArr);
                Method method = clsM$10.getMethod("setDefaultSplitAttributes", prn$$ExternalSyntheticApiModelOutline0.m$3());
                Method method2 = clsM$10.getMethod("setFinishPrimaryWithPlaceholder", Integer.TYPE);
                Method method3 = clsM$10.getMethod("setTag", String.class);
                declaredConstructor.getClass();
                if (pyz.d(declaredConstructor)) {
                    method.getClass();
                    if (pyz.f(method) && pyz.c(method, prn$$ExternalSyntheticApiModelOutline0.m$10())) {
                        method2.getClass();
                        if (pyz.f(method2) && pyz.c(method2, prn$$ExternalSyntheticApiModelOutline0.m$10())) {
                            method3.getClass();
                            if (pyz.f(method3) && pyz.c(method3, prn$$ExternalSyntheticApiModelOutline0.m$10())) {
                                z = true;
                            }
                        }
                    }
                }
                return Boolean.valueOf(z);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean e() {
        return d() && pyz.a("#invalidateTopVisibleSplitAttributes is not valid", new fdae() { // from class: pus
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() throws NoSuchMethodException, SecurityException {
                Method method = this.a.b().getMethod("invalidateTopVisibleSplitAttributes", null);
                method.getClass();
                return Boolean.valueOf(pyz.f(method));
            }
        }) && pyz.a("#updateSplitAttributes is not valid", new fdae() { // from class: pun
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() throws NoSuchMethodException, SecurityException {
                Method method = this.a.b().getMethod("updateSplitAttributes", IBinder.class, prn$$ExternalSyntheticApiModelOutline0.m$3());
                method.getClass();
                return Boolean.valueOf(pyz.f(method));
            }
        }) && pyz.a("SplitInfo#getToken is not valid", new fdae() { // from class: puf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() throws NoSuchMethodException, SecurityException {
                Method method = prn$$ExternalSyntheticApiModelOutline0.m$6().getMethod("getToken", null);
                method.getClass();
                boolean z = false;
                if (pyz.f(method) && pyz.c(method, IBinder.class)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean f() {
        return e() && pyz.a("ActivityStack#getActivityToken is not valid", new fdae() { // from class: pvi
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() throws NoSuchMethodException, SecurityException {
                Method method = prn$$ExternalSyntheticApiModelOutline0.m$13().getMethod("getActivityStackToken", null);
                method.getClass();
                boolean z = false;
                if (pyz.f(method) && pyz.c(method, prn$$ExternalSyntheticApiModelOutline0.m$28())) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        }) && pyz.a("registerActivityStackCallback is not valid", new fdae() { // from class: pvq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() throws NoSuchMethodException, SecurityException {
                Method method = this.a.b().getMethod("registerActivityStackCallback", Executor.class, prn$$ExternalSyntheticApiModelOutline0.m$4());
                method.getClass();
                return Boolean.valueOf(pyz.f(method));
            }
        }) && pyz.a("unregisterActivityStackCallback is not valid", new fdae() { // from class: pvx
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() throws NoSuchMethodException, SecurityException {
                Method method = this.a.b().getMethod("unregisterActivityStackCallback", prn$$ExternalSyntheticApiModelOutline0.m$4());
                method.getClass();
                return Boolean.valueOf(pyz.f(method));
            }
        }) && pyz.a("#pin(unPin)TopActivityStack is not valid", new fdae() { // from class: ptz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() throws NoSuchMethodException, SecurityException {
                Method method = prn$$ExternalSyntheticApiModelOutline0.m$5().getMethod("isSticky", null);
                pvz pvzVar = this.a;
                boolean z = false;
                Method method2 = pvzVar.b().getMethod("pinTopActivityStack", Integer.TYPE, prn$$ExternalSyntheticApiModelOutline0.m$5());
                Method method3 = pvzVar.b().getMethod("unpinTopActivityStack", Integer.TYPE);
                method.getClass();
                if (pyz.f(method) && pyz.c(method, Boolean.TYPE)) {
                    method2.getClass();
                    if (pyz.f(method2) && pyz.c(method2, Boolean.TYPE)) {
                        method3.getClass();
                        if (pyz.f(method3)) {
                            z = true;
                        }
                    }
                }
                return Boolean.valueOf(z);
            }
        }) && pyz.a("updateSplitAttributes is not valid", new fdae() { // from class: pvs
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() throws NoSuchMethodException, SecurityException {
                Method method = this.a.b().getMethod("updateSplitAttributes", prn$$ExternalSyntheticApiModelOutline0.m$7(), prn$$ExternalSyntheticApiModelOutline0.m$3());
                method.getClass();
                return Boolean.valueOf(pyz.f(method));
            }
        }) && pyz.a("SplitInfo#getSplitInfoToken is not valid", new fdae() { // from class: pua
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() throws NoSuchMethodException, SecurityException {
                Method method = prn$$ExternalSyntheticApiModelOutline0.m$6().getMethod("getSplitInfoToken", null);
                method.getClass();
                boolean z = false;
                if (pyz.f(method) && pyz.c(method, prn$$ExternalSyntheticApiModelOutline0.m$7())) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        }) && pyz.a("Class AnimationBackground is not valid", new fdae() { // from class: puy
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Removed duplicated region for block: B:21:0x008b  */
            @Override // defpackage.fdae
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invoke() throws NoSuchFieldException, NoSuchMethodException, SecurityException {
                boolean z = true;
                Class<?>[] clsArr = {Integer.TYPE};
                Class clsM$20 = prn$$ExternalSyntheticApiModelOutline0.m$20();
                Method method = clsM$20.getMethod("createColorBackground", clsArr);
                Field declaredField = clsM$20.getDeclaredField("ANIMATION_BACKGROUND_DEFAULT");
                Class clsM$22 = prn$$ExternalSyntheticApiModelOutline0.m$22();
                Method method2 = clsM$22.getMethod("getColor", null);
                Method method3 = prn$$ExternalSyntheticApiModelOutline0.m$3().getMethod("getAnimationBackground", null);
                Method method4 = prn$$ExternalSyntheticApiModelOutline0.m$17().getMethod("setAnimationBackground", prn$$ExternalSyntheticApiModelOutline0.m$20());
                method.getClass();
                if (pyz.f(method) && pyz.c(method, clsM$22)) {
                    declaredField.getClass();
                    if (pyz.e(declaredField)) {
                        method2.getClass();
                        if (pyz.f(method2) && pyz.c(method2, Integer.TYPE)) {
                            method3.getClass();
                            if (pyz.f(method3) && pyz.c(method3, clsM$20)) {
                                method4.getClass();
                                if (!pyz.f(method4) || !pyz.c(method4, prn$$ExternalSyntheticApiModelOutline0.m$17())) {
                                }
                            }
                        }
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        }) && pyz.a("Class ActivityStack.Token is not valid", new fdae() { // from class: pvy
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Removed duplicated region for block: B:17:0x0064  */
            @Override // defpackage.fdae
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invoke() throws NoSuchFieldException, NoSuchMethodException, SecurityException {
                Class clsM$28 = prn$$ExternalSyntheticApiModelOutline0.m$28();
                Method method = clsM$28.getMethod("toBundle", null);
                boolean z = true;
                Method method2 = clsM$28.getMethod("readFromBundle", Bundle.class);
                Method method3 = clsM$28.getMethod("createFromBinder", IBinder.class);
                Field declaredField = clsM$28.getDeclaredField("INVALID_ACTIVITY_STACK_TOKEN");
                method.getClass();
                if (pyz.f(method) && pyz.c(method, Bundle.class)) {
                    method2.getClass();
                    if (pyz.f(method2) && pyz.c(method2, clsM$28)) {
                        method3.getClass();
                        if (pyz.f(method3) && pyz.c(method3, clsM$28)) {
                            declaredField.getClass();
                            if (!pyz.e(declaredField)) {
                            }
                        }
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        }) && pyz.a("Class WindowAttributes is not valid", new fdae() { // from class: pup
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Removed duplicated region for block: B:15:0x005d  */
            @Override // defpackage.fdae
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invoke() throws NoSuchMethodException, SecurityException {
                Class clsM$16 = prn$$ExternalSyntheticApiModelOutline0.m$16();
                Method method = clsM$16.getMethod("getDimAreaBehavior", null);
                Method method2 = prn$$ExternalSyntheticApiModelOutline0.m$3().getMethod("getWindowAttributes", null);
                boolean z = true;
                Method method3 = prn$$ExternalSyntheticApiModelOutline0.m$17().getMethod("setWindowAttributes", prn$$ExternalSyntheticApiModelOutline0.m$16());
                method.getClass();
                if (pyz.f(method) && pyz.c(method, Integer.TYPE)) {
                    method2.getClass();
                    if (pyz.f(method2) && pyz.c(method2, clsM$16)) {
                        method3.getClass();
                        if (!pyz.f(method3) || !pyz.c(method3, prn$$ExternalSyntheticApiModelOutline0.m$17())) {
                        }
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        }) && pyz.a("SplitInfo.Token is not valid", new fdae() { // from class: puq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() throws NoSuchMethodException, SecurityException {
                Class clsM$7 = prn$$ExternalSyntheticApiModelOutline0.m$7();
                Method method = clsM$7.getMethod("createFromBinder", IBinder.class);
                method.getClass();
                return Boolean.valueOf(pyz.f(method) && pyz.c(method, clsM$7));
            }
        }) && pyz.a("Class EmbeddingConfiguration.Builder is not valid", new fdae() { // from class: pur
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() throws NoSuchMethodException, SecurityException {
                Method method = pth.class.getMethod("b", pti.class);
                method.getClass();
                return Boolean.valueOf(pyz.f(method) && pyz.c(method, pth.class));
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean g() {
        return f() && pyz.a("ActivityEmbeddingComponent#getEmbeddedActivityWindowInfo is not valid", new fdae() { // from class: pul
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() throws NoSuchMethodException, SecurityException {
                Method method = this.a.b().getMethod("getEmbeddedActivityWindowInfo", Activity.class);
                method.getClass();
                return Boolean.valueOf(pyz.f(method) && pyz.c(method, prn$$ExternalSyntheticApiModelOutline0.m$14()));
            }
        }) && pyz.a("ActivityEmbeddingComponent#setEmbeddedActivityWindowInfoCallback is not valid", new fdae() { // from class: pty
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() throws NoSuchMethodException, SecurityException {
                Method method = this.a.b().getMethod("setEmbeddedActivityWindowInfoCallback", Executor.class, prn$$ExternalSyntheticApiModelOutline0.m$4());
                method.getClass();
                return Boolean.valueOf(pyz.f(method));
            }
        }) && pyz.a("ActivityEmbeddingComponent#clearEmbeddedActivityWindowInfoCallback is not valid", new fdae() { // from class: puc
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() throws NoSuchMethodException, SecurityException {
                Method method = this.a.b().getMethod("clearEmbeddedActivityWindowInfoCallback", null);
                method.getClass();
                return Boolean.valueOf(pyz.f(method));
            }
        }) && pyz.a("SplitAttributes#getDividerAttributes is not valid", new fdae() { // from class: pvm
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() throws NoSuchMethodException, SecurityException {
                Method method = prn$$ExternalSyntheticApiModelOutline0.m$3().getMethod("getDividerAttributes", null);
                method.getClass();
                boolean z = false;
                if (pyz.f(method) && pyz.c(method, prn$$ExternalSyntheticApiModelOutline0.m$19())) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        }) && pyz.a("SplitAttributes#setDividerAttributes is not valid", new fdae() { // from class: puv
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() throws NoSuchMethodException, SecurityException {
                Method method = prn$$ExternalSyntheticApiModelOutline0.m$17().getMethod("setDividerAttributes", prn$$ExternalSyntheticApiModelOutline0.m$19());
                method.getClass();
                return Boolean.valueOf(pyz.f(method) && pyz.c(method, prn$$ExternalSyntheticApiModelOutline0.m$17()));
            }
        }) && pyz.a("Class EmbeddedActivityWindowInfo is not valid", new fdae() { // from class: pvk
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() throws NoSuchMethodException, SecurityException {
                Class clsM$14 = prn$$ExternalSyntheticApiModelOutline0.m$14();
                Method method = clsM$14.getMethod("getActivity", null);
                Method method2 = clsM$14.getMethod("isEmbedded", null);
                Method method3 = clsM$14.getMethod("getTaskBounds", null);
                Method method4 = clsM$14.getMethod("getActivityStackBounds", null);
                method.getClass();
                boolean z = false;
                if (pyz.f(method) && pyz.c(method, Activity.class)) {
                    method2.getClass();
                    if (pyz.f(method2) && pyz.c(method2, Boolean.TYPE)) {
                        method3.getClass();
                        if (pyz.f(method3) && pyz.c(method3, Rect.class)) {
                            method4.getClass();
                            if (pyz.f(method4) && pyz.c(method4, Rect.class)) {
                                z = true;
                            }
                        }
                    }
                }
                return Boolean.valueOf(z);
            }
        }) && pyz.a("Class DividerAttributes is not valid", new fdae() { // from class: pvo
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() throws NoSuchMethodException, SecurityException {
                Class clsM$19 = prn$$ExternalSyntheticApiModelOutline0.m$19();
                Method method = clsM$19.getMethod("getDividerType", null);
                Method method2 = clsM$19.getMethod("getWidthDp", null);
                Method method3 = clsM$19.getMethod("getPrimaryMinRatio", null);
                Method method4 = clsM$19.getMethod("getPrimaryMaxRatio", null);
                Method method5 = clsM$19.getMethod("getDividerColor", null);
                method.getClass();
                boolean z = false;
                if (pyz.f(method) && pyz.c(method, Integer.TYPE)) {
                    method2.getClass();
                    if (pyz.f(method2) && pyz.c(method2, Integer.TYPE)) {
                        method3.getClass();
                        if (pyz.f(method3) && pyz.c(method3, Float.TYPE)) {
                            method4.getClass();
                            if (pyz.f(method4) && pyz.c(method4, Float.TYPE)) {
                                method5.getClass();
                                if (pyz.f(method5) && pyz.c(method5, Integer.TYPE)) {
                                    z = true;
                                }
                            }
                        }
                    }
                }
                return Boolean.valueOf(z);
            }
        }) && pyz.a("Class DividerAttributes.Builder is not valid", new fdae() { // from class: puu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Removed duplicated region for block: B:23:0x00ab  */
            @Override // defpackage.fdae
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invoke() throws NoSuchMethodException, SecurityException {
                boolean z = true;
                Class<?>[] clsArr = {Integer.TYPE};
                Class clsM$12 = prn$$ExternalSyntheticApiModelOutline0.m$12();
                Constructor declaredConstructor = clsM$12.getDeclaredConstructor(clsArr);
                Constructor declaredConstructor2 = clsM$12.getDeclaredConstructor(prn$$ExternalSyntheticApiModelOutline0.m$19());
                Method method = clsM$12.getMethod("setWidthDp", Integer.TYPE);
                Method method2 = clsM$12.getMethod("setPrimaryMinRatio", Float.TYPE);
                Method method3 = clsM$12.getMethod("setPrimaryMaxRatio", Float.TYPE);
                Method method4 = clsM$12.getMethod("setDividerColor", Integer.TYPE);
                declaredConstructor.getClass();
                if (pyz.d(declaredConstructor)) {
                    declaredConstructor2.getClass();
                    if (pyz.d(declaredConstructor2)) {
                        method.getClass();
                        if (pyz.f(method) && pyz.c(method, prn$$ExternalSyntheticApiModelOutline0.m$12())) {
                            method2.getClass();
                            if (pyz.f(method2) && pyz.c(method2, prn$$ExternalSyntheticApiModelOutline0.m$12())) {
                                method3.getClass();
                                if (pyz.f(method3) && pyz.c(method3, prn$$ExternalSyntheticApiModelOutline0.m$12())) {
                                    method4.getClass();
                                    if (!pyz.f(method4) || !pyz.c(method4, prn$$ExternalSyntheticApiModelOutline0.m$12())) {
                                    }
                                }
                            }
                        } else {
                            z = false;
                        }
                    }
                }
                return Boolean.valueOf(z);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean h() {
        return g() && pyz.a("SplitAttributes#getAnimationParams is not valid", new fdae() { // from class: pui
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() throws NoSuchMethodException, SecurityException {
                Method method = prn$$ExternalSyntheticApiModelOutline0.m$3().getMethod("getAnimationParams", null);
                method.getClass();
                boolean z = false;
                if (pyz.f(method) && pyz.c(method, prn$$ExternalSyntheticApiModelOutline0.m$11())) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        }) && pyz.a("SplitAttributes#setAnimationParams is not valid", new fdae() { // from class: pvu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() throws NoSuchMethodException, SecurityException {
                Method method = prn$$ExternalSyntheticApiModelOutline0.m$17().getMethod("setAnimationParams", prn$$ExternalSyntheticApiModelOutline0.m$11());
                method.getClass();
                return Boolean.valueOf(pyz.f(method) && pyz.c(method, prn$$ExternalSyntheticApiModelOutline0.m$17()));
            }
        }) && pyz.a("DividerAttributes#isDraggingToFullscreenAllowed is not valid", new fdae() { // from class: pvj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() throws NoSuchMethodException, SecurityException {
                Method method = prn$$ExternalSyntheticApiModelOutline0.m$19().getMethod("isDraggingToFullscreenAllowed", null);
                method.getClass();
                boolean z = false;
                if (pyz.f(method) && pyz.c(method, Boolean.TYPE)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        }) && pyz.a("DividerAttributes.Builder#setDraggingToFullscreenAllowed is not valid", new fdae() { // from class: puj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() throws NoSuchMethodException, SecurityException {
                Method method = prn$$ExternalSyntheticApiModelOutline0.m$12().getMethod("setDraggingToFullscreenAllowed", Boolean.TYPE);
                method.getClass();
                return Boolean.valueOf(pyz.f(method) && pyz.c(method, prn$$ExternalSyntheticApiModelOutline0.m$12()));
            }
        }) && pyz.a("Class AnimationParams is not valid", new fdae() { // from class: puz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() throws NoSuchFieldException, NoSuchMethodException, SecurityException {
                Class clsM$11 = prn$$ExternalSyntheticApiModelOutline0.m$11();
                Field declaredField = clsM$11.getDeclaredField("DEFAULT_ANIMATION_RESOURCES_ID");
                Method method = clsM$11.getMethod("getAnimationBackground", null);
                Method method2 = clsM$11.getMethod("getOpenAnimationResId", null);
                Method method3 = clsM$11.getMethod("getCloseAnimationResId", null);
                Method method4 = clsM$11.getMethod("getChangeAnimationResId", null);
                declaredField.getClass();
                boolean z = false;
                if (pyz.e(declaredField)) {
                    method.getClass();
                    if (pyz.f(method) && pyz.c(method, prn$$ExternalSyntheticApiModelOutline0.m$20())) {
                        method2.getClass();
                        if (pyz.f(method2) && pyz.c(method2, Integer.TYPE)) {
                            method3.getClass();
                            if (pyz.f(method3) && pyz.c(method3, Integer.TYPE)) {
                                method4.getClass();
                                if (pyz.f(method4) && pyz.c(method4, Integer.TYPE)) {
                                    z = true;
                                }
                            }
                        }
                    }
                }
                return Boolean.valueOf(z);
            }
        }) && pyz.a("Class AnimationParams.Builder is not valid", new fdae() { // from class: puw
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Removed duplicated region for block: B:19:0x0085  */
            @Override // defpackage.fdae
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invoke() throws NoSuchMethodException, SecurityException {
                boolean z = true;
                Class<?>[] clsArr = {prn$$ExternalSyntheticApiModelOutline0.m$20()};
                Class clsM$21 = prn$$ExternalSyntheticApiModelOutline0.m$21();
                Method method = clsM$21.getMethod("setAnimationBackground", clsArr);
                Method method2 = clsM$21.getMethod("setOpenAnimationResId", Integer.TYPE);
                Method method3 = clsM$21.getMethod("setCloseAnimationResId", Integer.TYPE);
                Method method4 = clsM$21.getMethod("setChangeAnimationResId", Integer.TYPE);
                method.getClass();
                if (pyz.f(method) && pyz.c(method, prn$$ExternalSyntheticApiModelOutline0.m$21())) {
                    method2.getClass();
                    if (pyz.f(method2) && pyz.c(method2, prn$$ExternalSyntheticApiModelOutline0.m$21())) {
                        method3.getClass();
                        if (pyz.f(method3) && pyz.c(method3, prn$$ExternalSyntheticApiModelOutline0.m$21())) {
                            method4.getClass();
                            if (!pyz.f(method4) || !pyz.c(method4, prn$$ExternalSyntheticApiModelOutline0.m$21())) {
                            }
                        }
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        });
    }
}
