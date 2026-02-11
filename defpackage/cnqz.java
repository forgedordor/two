package defpackage;

import android.net.Uri;
import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;
import j$.time.Duration;
import j$.time.Instant;
import j$.util.Collection;
import j$.util.Optional;
import java.util.ArrayList;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cnqz {
    public static final cqce a = cqce.g("BugleDataModel", "ForwardSyncBatchExecutor");
    public final eosc b;
    public final crqv c;
    public final cogw d;
    public final fcsu e;
    public final fcsu f;
    public final fcsu g;
    public final fcsu h;
    public final fcsu i;
    public final fcsu j;
    public final fcsu k;
    public final fcsu l;
    public final fcsu m;
    public final fcsu n;
    public final cmsk o;
    public final bxlc p;
    public final fcsu q;
    public final fcsu r;
    public final fcsu s;
    private final fcsu t;
    private final fcsu u;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cnqz(eosc eoscVar, crqv crqvVar, cogw cogwVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8, fcsu fcsuVar9, fcsu fcsuVar10, cmsk cmskVar, bxlc bxlcVar, fcsu fcsuVar11, fcsu fcsuVar12, fcsu fcsuVar13, fcsu fcsuVar14, fcsu fcsuVar15) {
        this.b = eoscVar;
        this.c = crqvVar;
        this.d = cogwVar;
        this.e = fcsuVar;
        this.f = fcsuVar2;
        this.g = fcsuVar3;
        this.h = fcsuVar4;
        this.i = fcsuVar5;
        this.j = fcsuVar6;
        this.k = fcsuVar7;
        this.l = fcsuVar8;
        this.m = fcsuVar9;
        this.n = fcsuVar10;
        this.o = cmskVar;
        this.p = bxlcVar;
        this.t = fcsuVar11;
        this.u = fcsuVar12;
        this.q = fcsuVar13;
        this.r = fcsuVar14;
        this.s = fcsuVar15;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void b(cnrx cnrxVar, ArrayList arrayList, ArrayList arrayList2, ctz ctzVar, long j, long j2) {
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            cmoc cmocVar = (cmoc) arrayList.get(i);
            if (!cmocVar.l) {
                cmocVar.l = e(cmocVar.k, cmocVar.f < j);
            }
            cnrxVar.a.add(cmocVar);
            i++;
        }
        if (j2 > Long.MIN_VALUE) {
            ejyb.a(arrayList2.size() == ctzVar.b());
            for (int i2 = 0; i2 < ctzVar.b(); i2++) {
                cmny cmnyVar = (cmny) arrayList2.get(i2);
                if (!cmnyVar.m) {
                    cmnyVar.m = e(cmnyVar.l, cmnyVar.g < j);
                }
                if (((Boolean) ((cczi) cnrt.h.get()).e()).booleanValue() && cmnyVar.l()) {
                    cnrxVar.c.add(cmnyVar);
                } else {
                    cnrxVar.b.add(cmnyVar);
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean e(boolean z, boolean z2) {
        return z2 || z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Duration a(Instant instant) {
        return Duration.between(instant, this.d.f());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(ctz ctzVar, cmsk cmskVar) {
        cmsk cmskVar2;
        alqm alqmVarF;
        int i = 0;
        while (i < ctzVar.b()) {
            cmny cmnyVar = (cmny) ctzVar.e(i);
            if (cmnyVar.k()) {
                cmskVar2 = cmskVar;
                alqmVarF = null;
            } else {
                cmskVar2 = cmskVar;
                cmtz cmtzVarA = cmskVar2.a(cmmo.c, cmnyVar.i, cmnyVar.a, Integer.valueOf(cmnyVar.q));
                cqaz.l(cmtzVarA);
                ArrayList arrayList = cmtzVarA.b;
                cqaz.k(!arrayList.isEmpty());
                if (arrayList.size() == 1 && ((alqm) arrayList.get(0)).D()) {
                    cqbd cqbdVarE = a.e();
                    cqbdVarE.I("MMS message has unknown sender from thread data.");
                    cqbdVarE.A(ConversationSuggestion.SUGGESTION_PROPERTY_WEB_URI, cmnyVar.a);
                    cqbdVarE.z("threadId", cmnyVar.i);
                    cqbdVarE.r();
                }
                cmqj cmqjVar = (cmqj) this.f.b();
                String str = cmnyVar.a;
                int i2 = cmnyVar.q;
                Optional optionalAh = cmqjVar.ah(cmtzVarA, str);
                if (!optionalAh.isEmpty()) {
                    alqm alqmVar = (alqm) optionalAh.get();
                    cczv cczvVar = alvx.a;
                    if (cssr.g(alqmVar.k(((Boolean) new aluj().get()).booleanValue()))) {
                        cqbd cqbdVarE2 = a.e();
                        cqbdVarE2.I("Could not find sender of incoming MMS, using 'unknown sender'.");
                        cqbdVarE2.A(ConversationSuggestion.SUGGESTION_PROPERTY_WEB_URI, cmnyVar.a);
                        cqbdVarE2.r();
                        alqmVarF = ((alrj) this.u.b()).f();
                        ((ains) this.t.b()).c("Bugle.Telephony.ForwardSync.NullOrEmptyMmsSender");
                    } else {
                        alqmVarF = (alqm) optionalAh.get();
                    }
                }
            }
            cmnyVar.r = alqmVarF;
            i++;
            cmskVar = cmskVar2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(ctz ctzVar) {
        eieu eieuVarK = eiiy.k("ForwardSync#setMmsSendersAndEnvelopes");
        for (int i = 0; i < ctzVar.b(); i++) {
            try {
                cmny cmnyVar = (cmny) ctzVar.e(i);
                if (cmnyVar.g() == null) {
                    a.r("MMS message found with null URI: " + cmnyVar.a);
                } else {
                    cmqj cmqjVar = (cmqj) this.f.b();
                    Uri uriG = cmnyVar.g();
                    uriG.getClass();
                    int i2 = cmnyVar.q;
                    cmqi cmqiVarAi = cmqjVar.ai(uriG);
                    cmnyVar.s = cmqiVarAi;
                    ekhx ekhxVar = ((cmmn) cmqiVarAi).d;
                    cmnyVar.r = (alqm) Collection.EL.stream(ekhxVar).findFirst().orElse(((alrj) this.u.b()).f());
                    if (ekhxVar.isEmpty()) {
                        cqbd cqbdVarE = a.e();
                        cqbdVarE.I("Could not find sender of incoming MMS, using 'unknown sender'.");
                        cqbdVarE.A(ConversationSuggestion.SUGGESTION_PROPERTY_WEB_URI, cmnyVar.a);
                        cqbdVarE.r();
                    }
                }
            } catch (Throwable th) {
                try {
                    eieuVarK.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        eieuVarK.close();
    }
}
