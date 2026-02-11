package defpackage;

import j$.util.Optional;
import java.util.concurrent.Callable;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ajjx {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/analytics/statistics/cobalt/ActiveUserActionCobaltLogger");
    public final Optional b;
    public final dcdc c;
    private final ajke d;
    private final fcsu e;
    private final eosc f;
    private final eosc g;
    private final eosc h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ajjx(Optional optional, dcdc dcdcVar, ajke ajkeVar, fcsu fcsuVar, eosc eoscVar, eosc eoscVar2, eosc eoscVar3) {
        this.b = optional;
        this.c = dcdcVar;
        this.d = ajkeVar;
        this.e = fcsuVar;
        this.f = eoscVar;
        this.g = eoscVar2;
        this.h = eoscVar3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void d(eieu eieuVar, eosc eoscVar) {
        eiju eijuVarF = eijx.f(new Runnable() { // from class: ajju
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                ajjx ajjxVar = this.a;
                ((ajkc) ajjxVar.b.get()).a(1L, ajjxVar.a());
            }
        }, eoscVar);
        eieuVar.b(eijuVarF);
        auvh.h(eijuVarF);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ekgb a() {
        int i;
        int i2;
        i = 13;
        i2 = 12;
        switch (this.d.a()) {
            case "UNKNOWN":
                i = 1;
                break;
            case "OTHER":
                i = 2;
                break;
            case "US":
                i = 3;
                break;
            case "GB":
                i = 4;
                break;
            case "DE":
                i = 5;
                break;
            case "FR":
                i = 6;
                break;
            case "IN":
                i = 7;
                break;
            case "ES":
                i = 8;
                break;
            case "IT":
                i = 9;
                break;
            case "ZA":
                i = 10;
                break;
            case "BR":
                i = 11;
                break;
            case "MX":
                i = 12;
                break;
            case "CA":
                break;
            case "AU":
                i = 14;
                break;
            default:
                throw new IllegalArgumentException();
        }
        Integer numValueOf = Integer.valueOf(i - 1);
        switch (ajke.b()) {
            case "UNKNOWN":
                i2 = 1;
                break;
            case "OTHER":
                i2 = 2;
                break;
            case "SAMSUNG":
                i2 = 3;
                break;
            case "GOOGLE":
                i2 = 4;
                break;
            case "XIAOMI":
                i2 = 5;
                break;
            case "OPPO":
                i2 = 6;
                break;
            case "VIVO":
                i2 = 7;
                break;
            case "MOTOROLA":
                i2 = 8;
                break;
            case "TECNOMOBILELIMITED":
                i2 = 9;
                break;
            case "LG":
                i2 = 10;
                break;
            case "ONEPLUS":
                i2 = 11;
                break;
            case "HMDGLOBAL":
                break;
            default:
                throw new IllegalArgumentException();
        }
        return ekgb.t(numValueOf, Integer.valueOf(i2 - 1), Integer.valueOf((true == ((dggw) this.e.b()).o().isEmpty() ? 3 : 2) - 1));
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE, MOVE_EXCEPTION, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b() {
        eieu eieuVarK;
        if (((Boolean) ((cczi) ajkb.c.get()).e()).booleanValue()) {
            if (this.b.isPresent()) {
                eieuVarK = eiiy.k("ActiveUserActionCobaltLogger::logCobaltActiveUserMetric");
                try {
                    if (((Boolean) ((cczi) ajkb.f.get()).e()).booleanValue()) {
                        d(eieuVarK, this.g);
                    } else if (((Boolean) ((cczi) ajkb.e.get()).e()).booleanValue()) {
                        d(eieuVarK, this.h);
                    } else {
                        d(eieuVarK, this.f);
                    }
                    eieuVarK.close();
                } catch (Throwable th) {
                    throw th;
                }
            }
            eieuVarK = eiiy.k("ActiveUserActionCobaltLogger::logCobaltActiveUserMetricGmsCore");
            try {
                eiju eijuVarG = eijx.g(new Callable() { // from class: ajjv
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        ajjx ajjxVar = this.a;
                        defn defnVarA = ajjxVar.c.a(3, eonc.j(ajjxVar.a()));
                        defnVarA.t(new defe() { // from class: ajjw
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.defe
                            public final void d(Exception exc) {
                                if ((exc instanceof dcff) && ((dcff) exc).a() == 17) {
                                    return;
                                }
                                ((ekrd) ((ekrd) ((ekrd) ajjx.a.j()).g(exc)).h("com/google/android/apps/messaging/shared/analytics/statistics/cobalt/ActiveUserActionCobaltLogger", "logUnexpectedFailure", 149, "ActiveUserActionCobaltLogger.java")).t("Failed to log to Cobalt in GMS Core: %s", exc);
                            }
                        });
                        return defnVarA;
                    }
                }, this.h);
                eieuVarK.b(eijuVarG);
                auvh.h(eijuVarG);
                eieuVarK.close();
            } finally {
                try {
                    eieuVarK.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(boolean z) {
        if (z) {
            b();
        }
    }
}
