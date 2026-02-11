package defpackage;

import androidx.work.WorkerParameters;
import com.google.common.util.concurrent.ListenableFuture;
import j$.time.Duration;
import j$.time.Instant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class dawu implements egsc {
    public static final dawo a = new dawo();
    public static final ekrg b = ekrg.c("com/google/android/apps/messaging/welcome/v1/consent/VerificationWorker");
    private final fdjx c;
    private final fcsu d;
    private final fcsu e;
    private final fcsu f;
    private final fcsu g;
    private final fcsu h;
    private final fcsu i;
    private final fcsu j;
    private final fcsu k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dawu(fdjx fdjxVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8) {
        fdjxVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        fcsuVar7.getClass();
        this.c = fdjxVar;
        this.d = fcsuVar;
        this.e = fcsuVar2;
        this.f = fcsuVar3;
        this.g = fcsuVar4;
        this.h = fcsuVar5;
        this.i = fcsuVar6;
        this.j = fcsuVar7;
        this.k = fcsuVar8;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egsp
    public final /* synthetic */ ListenableFuture a(WorkerParameters workerParameters) {
        return egso.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egsc, defpackage.egsp
    public final ListenableFuture b(WorkerParameters workerParameters) {
        workerParameters.getClass();
        return auvw.c(this.c, fcyi.a, fdjz.a, new dawr(this, workerParameters, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final qap d(WorkerParameters workerParameters) {
        fcsu fcsuVar = this.e;
        long jLongValue = ((Number) fcsuVar.b()).longValue();
        int i = workerParameters.e;
        if (i < jLongValue) {
            dawo.b(a.g(i, "Marking for retry. Current attempt count is "));
            return new qan();
        }
        dawo.b("Max attempt count " + fcsuVar.b() + " reached. Failing");
        return new qam();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(fcxy fcxyVar) throws Throwable {
        dawp dawpVar;
        if (fcxyVar instanceof dawp) {
            dawpVar = (dawp) fcxyVar;
            int i = dawpVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dawpVar.c = i - Integer.MIN_VALUE;
            } else {
                dawpVar = new dawp(this, fcxyVar);
            }
        }
        Object objC = dawpVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dawpVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            ctcm ctcmVar = (ctcm) this.d.b();
            dawpVar.c = 1;
            objC = ctcmVar.c(dawpVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        Instant instant = (Instant) objC;
        if (instant == null) {
            return null;
        }
        Instant instantF = ((cogw) this.k.b()).f();
        instantF.getClass();
        return eooc.a(instantF, instant);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(fcxy fcxyVar) throws Throwable {
        dawq dawqVar;
        Set set;
        if (fcxyVar instanceof dawq) {
            dawqVar = (dawq) fcxyVar;
            int i = dawqVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dawqVar.c = i - Integer.MIN_VALUE;
            } else {
                dawqVar = new dawq(this, fcxyVar);
            }
        }
        Object objF = dawqVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dawqVar.c;
        if (i2 == 0) {
            fctl.b(objF);
            ctcm ctcmVar = (ctcm) this.d.b();
            dawqVar.c = 1;
            objF = ctcmVar.f(dawqVar);
            if (objF != fcylVar) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Instant instant = dawqVar.d;
                fctl.b(objF);
                return instant;
            }
            fctl.b(objF);
            set = (Set) objF;
            if (!set.isEmpty()) {
                return null;
            }
            Instant instantF = ((cogw) this.k.b()).f();
            ctcm ctcmVar2 = (ctcm) this.d.b();
            ArrayList arrayList = new ArrayList(fcva.p(set, 10));
            Iterator it = set.iterator();
            while (it.hasNext()) {
                arrayList.add(((dggk) it.next()).toString());
            }
            ekhx ekhxVarF = ekfv.f(arrayList);
            dawqVar.d = instantF;
            dawqVar.c = 3;
            return ctcmVar2.i(ekhxVarF, instantF, dawqVar) != fcylVar ? instantF : fcylVar;
        }
        fctl.b(objF);
        Instant instant2 = (Instant) objF;
        if (instant2 != null) {
            return instant2;
        }
        dghj dghjVar = (dghj) this.f.b();
        dawqVar.c = 2;
        objF = dghjVar.j(dawqVar);
        if (objF != fcylVar) {
            set = (Set) objF;
            if (!set.isEmpty()) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(fcxy fcxyVar) throws Throwable {
        daws dawsVar;
        if (fcxyVar instanceof daws) {
            dawsVar = (daws) fcxyVar;
            int i = dawsVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dawsVar.c = i - Integer.MIN_VALUE;
            } else {
                dawsVar = new daws(this, fcxyVar);
            }
        }
        Object objA = dawsVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dawsVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            dcoc dcocVar = (dcoc) this.i.b();
            dcop dcopVar = new dcop();
            dcopVar.a = "am_profiles";
            dcopVar.e = 1;
            defn defnVarA = dcocVar.a(dcopVar.a());
            dawsVar.c = 1;
            objA = auwr.a(defnVarA, dawsVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0116, code lost:
    
        if (r3.a((defpackage.egsh) r5, r9, r1) != r2) goto L52;
     */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00fa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(fcxy fcxyVar) throws Throwable {
        dawt dawtVar;
        Instant instant;
        Duration durationPlus;
        Duration duration;
        if (fcxyVar instanceof dawt) {
            dawtVar = (dawt) fcxyVar;
            int i = dawtVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dawtVar.c = i - Integer.MIN_VALUE;
            } else {
                dawtVar = new dawt(this, fcxyVar);
            }
        }
        Object objE = dawtVar.a;
        Object obj = fcyl.a;
        int i2 = dawtVar.c;
        try {
            try {
                if (i2 == 0) {
                    fctl.b(objE);
                    dawtVar.c = 1;
                    objE = e(dawtVar);
                    if (objE != obj) {
                    }
                    return obj;
                }
                if (i2 != 1) {
                    if (i2 == 2) {
                        fctl.b(objE);
                        instant = (Instant) objE;
                        if (instant != null) {
                            dawo.d("RCS provisioned timestamp is null. Skipping verification");
                            return true;
                        }
                        Object objB = this.g.b();
                        objB.getClass();
                        Duration durationOfHours = Duration.ofHours(((Number) objB).longValue());
                        Instant instantF = ((cogw) this.k.b()).f();
                        instantF.getClass();
                        durationPlus = eooc.a(instant, instantF).plus(durationOfHours);
                        durationPlus.getClass();
                        dawtVar.d = durationPlus;
                        dawtVar.c = 3;
                        if (g(dawtVar) != obj) {
                            dawo.b("Phone number verified.");
                            if (durationPlus.compareTo(Duration.ZERO) > 0) {
                            }
                            return true;
                        }
                        return obj;
                    }
                    if (i2 != 3) {
                        if (i2 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        duration = dawtVar.d;
                        try {
                            fctl.b(objE);
                        } catch (CancellationException unused) {
                        }
                        dawo.b("Additional phone number verification scheduled for after " + duration.toMinutes() + " minutes.");
                        return true;
                    }
                    Duration duration2 = dawtVar.d;
                    fctl.b(objE);
                    durationPlus = duration2;
                    dawo.b("Phone number verified.");
                    if (durationPlus.compareTo(Duration.ZERO) > 0) {
                        try {
                            dawo dawoVar = a;
                            Object objB2 = this.j.b();
                            objB2.getClass();
                            long minutes = durationPlus.toMinutes() + 1;
                            dawtVar.d = durationPlus;
                            dawtVar.c = 4;
                        } catch (CancellationException unused2) {
                        }
                    }
                    return true;
                }
                fctl.b(objE);
                Duration duration3 = (Duration) objE;
                if (duration3 == null) {
                    dawo.d("Consent Set timestamp is missing");
                    return false;
                }
                fcsu fcsuVar = this.h;
                if (duration3.toDays() > ((Number) fcsuVar.b()).longValue()) {
                    dawo.d("Verification could not be completed within " + fcsuVar.b() + " days.");
                    return true;
                }
                dawtVar.c = 2;
                objE = f(dawtVar);
                if (objE != obj) {
                    instant = (Instant) objE;
                    if (instant != null) {
                    }
                }
                return obj;
                duration = durationPlus;
                dawo.b("Additional phone number verification scheduled for after " + duration.toMinutes() + " minutes.");
                return true;
            } catch (Throwable th) {
                dawo.c("Failed to queue verification work request", th);
                return false;
            }
        } catch (Throwable th2) {
            dawo.c("Failed to verify phone number", th2);
            return false;
        }
    }

    @Override // defpackage.egsp
    public final /* synthetic */ void c(egsf egsfVar) {
    }
}
