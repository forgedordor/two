package defpackage;

import android.net.Uri;
import com.google.android.apps.messaging.R;
import j$.time.Duration;
import j$.time.Instant;
import j$.util.DesugarCollections;
import j$.util.Optional;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dqee {
    public static final ekrg a = ekrg.c("com/google/android/libraries/compose/voice/recorder/VoiceRecordingManager");
    public static final dqcb b = dqcb.a;
    public final dqdh c;
    public final eony d;
    public final dqdk e;
    public final dpzv f;
    public final dnhq g;
    public final dqbu h;
    public final dnhr i;
    public final feav j;
    public Instant k;
    public fdlr l;
    public final fduf m;
    public final fdvc n;
    public final fduj o;
    private final fdjx p;
    private final fdjx q;
    private final fcyh r;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dqee(dqdh dqdhVar, fdjx fdjxVar, fdjx fdjxVar2, fcyh fcyhVar, eony eonyVar, dqdk dqdkVar, dpzv dpzvVar, dnhq dnhqVar, dqbu dqbuVar, Optional optional) {
        fdjxVar.getClass();
        fdjxVar2.getClass();
        fcyhVar.getClass();
        eonyVar.getClass();
        dqdkVar.getClass();
        dpzvVar.getClass();
        dnhqVar.getClass();
        this.c = dqdhVar;
        this.p = fdjxVar;
        this.q = fdjxVar2;
        this.r = fcyhVar;
        this.d = eonyVar;
        this.e = dqdkVar;
        this.f = dpzvVar;
        this.g = dnhqVar;
        this.h = dqbuVar;
        this.i = (dnhr) fdct.b(optional);
        this.j = new feaz();
        dqdm dqdmVar = dqdm.a;
        fduf fdufVarA = fdvf.a(dqdmVar);
        this.m = fdufVarA;
        this.n = fdtg.b(new fdua(fdufVarA, dpzvVar.d, new dqdz(null)), fdjxVar2, fdur.a, dqdmVar);
        this.o = dqdhVar.a.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Object m(fdap fdapVar, fcxy fcxyVar) {
        return fdin.a(this.r, new dqed(this, fdapVar, null), fcxyVar);
    }

    /* JADX DEBUG: Class process forced to load method for inline: dqcg.c(dqce):void */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final dojp a(Uri uri) {
        String string = uri.toString();
        string.getClass();
        Instant instantA = this.d.a();
        instantA.getClass();
        dqcb dqcbVar = b;
        Duration durationB = b();
        dqbv dqbvVar = (dqbv) dqbw.a.createBuilder();
        dqbvVar.getClass();
        List list = this.c.a.b;
        dqdk dqdkVar = this.e;
        dqcf dqcfVarA = null;
        if (!dqdkVar.d || list.isEmpty()) {
            list = null;
        }
        if (list != null) {
            ArrayList arrayList = new ArrayList(fcva.p(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((dqcd) it.next()).a));
            }
            dqce dqceVar = (dqce) dqcf.a.createBuilder();
            dqceVar.getClass();
            DesugarCollections.unmodifiableList(((dqcf) dqceVar.instance).b).getClass();
            dqcg.b(arrayList, dqceVar);
            dqcfVarA = dqcg.a(dqceVar);
        }
        if (dqcfVarA != null) {
            dqbx.b(dqcfVarA, dqbvVar);
        }
        return new dojp(((xks) dqdkVar.b).b, string, null, null, 0L, instantA, dqcbVar, durationB, dqbx.a(dqbvVar), 12);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Duration b() {
        Instant instant = this.k;
        instant.getClass();
        Duration durationBetween = Duration.between(instant, this.d.a());
        durationBetween.getClass();
        return durationBetween;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object c(dqbw dqbwVar, fcxy fcxyVar) {
        Object objM = m(new dqdq(this, dqbwVar, null), fcxyVar);
        return objM == fcyl.a ? objM : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object d(fcxy fcxyVar) {
        Object objM = m(new dqdr(this, null), fcxyVar);
        return objM == fcyl.a ? objM : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Exception exc, fcxy fcxyVar) throws Throwable {
        dqdt dqdtVar;
        if (fcxyVar instanceof dqdt) {
            dqdtVar = (dqdt) fcxyVar;
            int i = dqdtVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dqdtVar.c = i - Integer.MIN_VALUE;
            } else {
                dqdtVar = new dqdt(this, fcxyVar);
            }
        }
        Object objH = dqdtVar.a;
        Object obj = fcyl.a;
        int i2 = dqdtVar.c;
        if (i2 == 0) {
            fctl.b(objH);
            ((ekrd) ((ekrd) a.j()).g(exc).h("com/google/android/libraries/compose/voice/recorder/VoiceRecordingManager", "handleError", 249, "VoiceRecordingManager.kt")).q("Error occurred during recording.");
            this.e.c.e(exc);
            dqdtVar.c = 1;
            objH = h(true, dqdtVar);
            if (objH == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objH);
        }
        Uri uri = (Uri) objH;
        if (uri != null) {
            fdil.d(this.p, null, null, new dqdu(this, uri, null), 3);
        }
        k(R.string.audio_recording_error);
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object f(fcxy fcxyVar) {
        return m(new dqdy(this, null), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object g(fcxy fcxyVar) {
        Object objM = m(new dqea(this, null), fcxyVar);
        return objM == fcyl.a ? objM : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(boolean z, fcxy fcxyVar) throws Throwable {
        dqeb dqebVar;
        if (fcxyVar instanceof dqeb) {
            dqebVar = (dqeb) fcxyVar;
            int i = dqebVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dqebVar.c = i - Integer.MIN_VALUE;
            } else {
                dqebVar = new dqeb(this, fcxyVar);
            }
        }
        Object objD = dqebVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dqebVar.c;
        if (i2 == 0) {
            fctl.b(objD);
            this.f.c();
            dqdj dqdjVar = this.e.c;
            if (z) {
                dqdjVar.d(b());
            } else {
                dqdjVar.f(b());
            }
            dqdh dqdhVar = this.c;
            if (true != dqdhVar.f()) {
                dqdhVar = null;
            }
            if (dqdhVar == null) {
                return null;
            }
            dqebVar.c = 1;
            objD = dqdhVar.d(dqebVar);
            if (objD == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objD);
                this.l = fdil.d(this.p, null, null, new dqec(this, null), 3);
                return null;
            }
            fctl.b(objD);
        }
        return (Uri) objD;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i(Uri uri) {
        fdil.d(this.p, null, null, new dqds(this, uri, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void j() {
        this.f.c();
        this.k = null;
        this.m.f(dqdm.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void k(int i) {
        this.f.c();
        this.m.f(new dqdl(i));
    }
}
