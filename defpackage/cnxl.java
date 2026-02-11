package defpackage;

import android.database.sqlite.SQLiteException;
import j$.time.Duration;
import j$.time.Instant;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cnxl implements cnxb {
    private static final cqce a = cqce.g("Bugle", "ForwardSyncEngineImpl");
    private static final ekrg b = ekrg.c("com/google/android/apps/messaging/shared/telephony/forwardsync/syncengine/impl/ForwardSyncEngineImpl");
    private final fcsu c;
    private final fcsu d;
    private final fcsu e;
    private final fcsu f;
    private final fcsu g;
    private final fcsu h;
    private final fcsu i;
    private final fcsu j;
    private final fcsu k;
    private final cogw l;
    private final dzuc m;
    private final cmqj n;
    private final fcsu o;
    private final fcsu p;
    private final fcsu q;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cnxl(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8, fcsu fcsuVar9, cogw cogwVar, dzuc dzucVar, cmqj cmqjVar, fcsu fcsuVar10, fcsu fcsuVar11, fcsu fcsuVar12) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        fcsuVar7.getClass();
        fcsuVar8.getClass();
        fcsuVar9.getClass();
        cogwVar.getClass();
        dzucVar.getClass();
        cmqjVar.getClass();
        fcsuVar10.getClass();
        fcsuVar12.getClass();
        this.c = fcsuVar;
        this.d = fcsuVar2;
        this.e = fcsuVar3;
        this.f = fcsuVar4;
        this.g = fcsuVar5;
        this.h = fcsuVar6;
        this.i = fcsuVar7;
        this.j = fcsuVar8;
        this.k = fcsuVar9;
        this.l = cogwVar;
        this.m = dzucVar;
        this.n = cmqjVar;
        this.o = fcsuVar10;
        this.p = fcsuVar11;
        this.q = fcsuVar12;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    private final int e(Instant instant) throws IOException {
        cnsx cnsxVarA = ((cnsy) this.c.b()).a(instant.toEpochMilli(), 9223372036854774807L);
        try {
            cnsxVarA.i(-1);
            int iD = cnsxVarA.d();
            fczl.a(cnsxVarA, null);
            return iD;
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // defpackage.cnxb
    public final cnyx a(Instant instant, Instant instant2) throws IOException {
        instant.getClass();
        instant2.getClass();
        cnsx cnsxVarA = ((cnsy) this.c.b()).a(instant.toEpochMilli(), instant2.toEpochMilli());
        try {
            cnyw cnywVar = (cnyw) cnyx.a.createBuilder();
            cnywVar.getClass();
            int iB = cnsx.b(cnsxVarA.d);
            cnywVar.copyOnWrite();
            ((cnyx) cnywVar.instance).c = iB;
            int iE = cnsxVarA.e(cnsxVarA.e, cnsxVarA.f);
            cnywVar.copyOnWrite();
            ((cnyx) cnywVar.instance).b = iE;
            evsn evsnVarBuild = cnywVar.build();
            evsnVarBuild.getClass();
            cnyx cnyxVar = (cnyx) evsnVarBuild;
            fczl.a(cnsxVarA, null);
            ((ekrd) b.h().h("com/google/android/apps/messaging/shared/telephony/forwardsync/syncengine/impl/ForwardSyncEngineImpl", "getDatabaseMessageCounts", 523, "ForwardSyncEngineImpl.kt")).u("Found [%d] messages in Telephony and [%d] messages in BugleDb.", cnyxVar.b, cnyxVar.c);
            return cnyxVar;
        } finally {
        }
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:14:0x0037 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:181:0x05ae */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:212:0x0029 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:243:0x0292 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:61:0x0205 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:63:0x0208 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 34, insn: 0x0281: MOVE (r7 I:??[OBJECT, ARRAY]) = (r34 I:??[OBJECT, ARRAY]) (LINE:642), block:B:98:0x0280 */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02c8 A[Catch: all -> 0x027f, TRY_ENTER, TRY_LEAVE, TryCatch #13 {all -> 0x027f, blocks: (B:56:0x01cb, B:58:0x01e3, B:104:0x02c8, B:59:0x01f0, B:95:0x025c, B:88:0x023f, B:89:0x0242), top: B:221:0x0113 }] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0388 A[Catch: all -> 0x0598, TRY_ENTER, TryCatch #26 {all -> 0x0598, blocks: (B:108:0x02d8, B:116:0x038a, B:120:0x039b, B:115:0x0388), top: B:237:0x02d8 }] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0404 A[Catch: all -> 0x0594, TryCatch #23 {all -> 0x0594, blocks: (B:122:0x03b3, B:130:0x03c7, B:136:0x040b, B:138:0x044d, B:157:0x055d, B:163:0x057e, B:164:0x0581, B:165:0x0582, B:131:0x03d1, B:132:0x03ef, B:133:0x03f0, B:134:0x03fa, B:135:0x0404, B:139:0x0453, B:141:0x0459, B:144:0x0479, B:150:0x0517, B:151:0x051a, B:152:0x051b, B:154:0x0545, B:155:0x0550, B:142:0x0469, B:148:0x0515, B:161:0x057c), top: B:232:0x03b3, inners: #9, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x044d A[Catch: all -> 0x0594, TRY_LEAVE, TryCatch #23 {all -> 0x0594, blocks: (B:122:0x03b3, B:130:0x03c7, B:136:0x040b, B:138:0x044d, B:157:0x055d, B:163:0x057e, B:164:0x0581, B:165:0x0582, B:131:0x03d1, B:132:0x03ef, B:133:0x03f0, B:134:0x03fa, B:135:0x0404, B:139:0x0453, B:141:0x0459, B:144:0x0479, B:150:0x0517, B:151:0x051a, B:152:0x051b, B:154:0x0545, B:155:0x0550, B:142:0x0469, B:148:0x0515, B:161:0x057c), top: B:232:0x03b3, inners: #9, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0582 A[Catch: all -> 0x0594, TRY_LEAVE, TryCatch #23 {all -> 0x0594, blocks: (B:122:0x03b3, B:130:0x03c7, B:136:0x040b, B:138:0x044d, B:157:0x055d, B:163:0x057e, B:164:0x0581, B:165:0x0582, B:131:0x03d1, B:132:0x03ef, B:133:0x03f0, B:134:0x03fa, B:135:0x0404, B:139:0x0453, B:141:0x0459, B:144:0x0479, B:150:0x0517, B:151:0x051a, B:152:0x051b, B:154:0x0545, B:155:0x0550, B:142:0x0469, B:148:0x0515, B:161:0x057c), top: B:232:0x03b3, inners: #9, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x037d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /* JADX WARN: Type inference failed for: r10v1, types: [eieu] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r16v0, types: [fcsu] */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r22v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v69 */
    /* JADX WARN: Type inference failed for: r4v70 */
    /* JADX WARN: Type inference failed for: r4v71 */
    /* JADX WARN: Type inference failed for: r4v72 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v27, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v0, types: [int] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r7v37 */
    /* JADX WARN: Type inference failed for: r7v6 */
    @Override // defpackage.cnxb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(cobo coboVar, fcxy fcxyVar) throws Throwable {
        cnxk cnxkVar;
        Throwable th;
        cnxi cnxiVar;
        cobo coboVar2;
        cnxi cnxiVar2;
        Instant instant;
        ?? H;
        Closeable closeable;
        Throwable th2;
        String str;
        cnxi cnxiVar3;
        cobo coboVar3;
        cnsx cnsxVar;
        cnsx cnsxVar2;
        Throwable th3;
        cnxi cnxiVar4;
        fdci fdciVar;
        cnsx cnsxVar3;
        String str2;
        cnxi cnxiVar5;
        Closeable closeable2;
        int iA;
        cnxi cnxiVar6;
        cnxi cnxiVar7;
        cnxi cnxiVar8;
        String str3;
        int i;
        cnsx cnsxVar4;
        Instant instant2;
        cnxu cnxuVar;
        cnxg cnxgVar;
        Closeable closeable3;
        Throwable th4;
        Throwable th5;
        cnxu cnxuVar2;
        int iOrdinal;
        ekgb ekgbVarR;
        cnxt cnxtVar;
        cnxj cnxjVar;
        ?? r4 = "Unexpected BatchStatus [";
        if (fcxyVar instanceof cnxk) {
            cnxkVar = (cnxk) fcxyVar;
            int i2 = cnxkVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cnxkVar.d = i2 - Integer.MIN_VALUE;
            } else {
                cnxkVar = new cnxk(this, fcxyVar);
            }
        }
        Object objC = cnxkVar.b;
        fcyl fcylVar = fcyl.a;
        ?? r7 = cnxkVar.d;
        try {
            if (r7 == 0) {
                fctl.b(objC);
                cnxi cnxiVar9 = new cnxi(this.l);
                cnxa cnxaVar = (cnxa) this.j.b();
                eiju eijuVarH = cnxaVar.g.h().h(new ejvr() { // from class: cnwp
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj) {
                        cnwl cnwlVar = (cnwl) obj;
                        cczi ccziVar = cnxa.a;
                        if ((cnwlVar.b & 8) == 0) {
                            return cnxa.c;
                        }
                        evvp evvpVar = cnwlVar.f;
                        if (evvpVar == null) {
                            evvpVar = evvp.a;
                        }
                        return evwz.d(evvpVar);
                    }
                }, cnxaVar.h);
                cnxkVar.a = coboVar;
                cnxkVar.f = cnxiVar9;
                cnxkVar.e = cnxiVar9;
                cnxkVar.d = 1;
                objC = fdxs.c(eijuVarH, cnxkVar);
                if (objC == fcylVar) {
                    return fcylVar;
                }
                cnxiVar = cnxiVar9;
                coboVar2 = coboVar;
                cnxiVar2 = cnxiVar9;
            } else {
                if (r7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cnxiVar = cnxkVar.e;
                cnxi cnxiVar10 = cnxkVar.f;
                ?? r5 = cnxkVar.a;
                fctl.b(objC);
                coboVar2 = r5;
                cnxiVar2 = cnxiVar10;
            }
            objC.getClass();
            instant = (Instant) objC;
            H = eiiy.h("ForwardSyncEngineImpl#scan");
            try {
                str = "messagesToMerge";
                try {
                } catch (Throwable th6) {
                    th2 = th6;
                    closeable = H;
                    r7 = cnxiVar2;
                }
            } catch (Throwable th7) {
                th = th7;
                closeable = H;
            }
        } catch (Throwable th8) {
            th = th8;
            th = th;
            try {
                throw th;
            } catch (Throwable th9) {
                fczl.a(r7, th);
                throw th9;
            }
        }
        try {
            if (!((crnp) this.f.b()).d()) {
                cnxgVar = new cnxg(cnxu.d);
            } else {
                if (!((asfb) this.q.b()).a() || ((crma) this.p.b()).j()) {
                    fcsu fcsuVar = this.e;
                    ((cmsk) fcsuVar.b()).b();
                    cnxd cnxdVar = new cnxd(coboVar2.a());
                    cnxf cnxfVar = new cnxf(null);
                    ?? r16 = fcsuVar;
                    Object objB = this.c.b();
                    objB.getClass();
                    cnxiVar3 = cnxiVar;
                    cnsx cnsxVarB = coboVar2.b((cnsy) objB);
                    coboVar3 = coboVar2;
                    try {
                        fdciVar = new fdci();
                        fdciVar.a = Instant.ofEpochMilli(Long.MIN_VALUE);
                    } catch (Throwable th10) {
                        th = th10;
                        cnsxVar = cnsxVarB;
                        closeable = H;
                        cnxiVar4 = cnxiVar2;
                    }
                    try {
                        try {
                            cnxiVar6 = new cnxi(this.l);
                            cnxiVar5 = cnxiVar2;
                            iA = -1;
                            try {
                                try {
                                    cnsxVarB.i(-1);
                                    iA = cnsxVarB.a();
                                    try {
                                        int iD = cnsxVarB.d();
                                        try {
                                            cqce cqceVar = a;
                                            cqbd cqbdVarA = cqceVar.a();
                                            str2 = "Unexpected BatchStatus [";
                                            try {
                                                cqbdVarA.I("Scanning cursors.");
                                                cqbdVarA.y("localTotal", iA);
                                                cqbdVarA.y("remoteTotal", iD);
                                                closeable2 = H;
                                                try {
                                                    cqbdVarA.y("maxMessagesToUpdate", cnxdVar.b);
                                                    int i3 = cnxdVar.a;
                                                    cqbdVarA.y("maxMessagesToScan", i3);
                                                    cqbdVarA.A("batchId", coboVar3.c());
                                                    cqbdVarA.A("syncId", coboVar3.d());
                                                    cqbdVarA.r();
                                                    cnsx cnsxVar5 = cnsxVarB;
                                                    try {
                                                        fdciVar.a = Instant.ofEpochMilli(cnsxVarB.k(i3, cnxdVar.c, cnxfVar.a, cnxfVar.c, cnxfVar.b, cnxfVar.d, cnxfVar.e, cnxfVar.g, (cmsk) r16.b(), cnxfVar.h));
                                                        int iC = cnsxVar5.c();
                                                        int iF = cnsxVar5.f();
                                                        try {
                                                            cqbd cqbdVarA2 = cqceVar.a();
                                                            String str4 = "messagesToMerge";
                                                            try {
                                                                cqbdVarA2.I("Scanned cursors.");
                                                                cqbdVarA2.y("localPos", iC);
                                                                cqbdVarA2.y("localTotal", iA);
                                                                cqbdVarA2.y("remotePos", iF);
                                                                cqbdVarA2.y("remoteTotal", iD);
                                                                cqbdVarA2.A("batchId", coboVar3.c());
                                                                cqbdVarA2.A("syncId", coboVar3.d());
                                                                cqbdVarA2.r();
                                                                fczl.a(cnxiVar6, null);
                                                                cmqj cmqjVar = this.n;
                                                                ctz ctzVar = cnxfVar.b;
                                                                cmqjVar.H(ctzVar);
                                                                if (((Boolean) avos.a.e()).booleanValue()) {
                                                                    ((cnqz) this.g.b()).d(ctzVar);
                                                                    r4 = cnsxVar5;
                                                                    cnsxVar4 = iD;
                                                                    i = iF;
                                                                    str3 = str4;
                                                                } else {
                                                                    ((cnqz) this.g.b()).c(ctzVar, (cmsk) this.e.b());
                                                                    r4 = cnsxVar5;
                                                                    cnsxVar4 = iD;
                                                                    i = iF;
                                                                    str3 = str4;
                                                                }
                                                            } catch (Throwable th11) {
                                                                th = th11;
                                                                th5 = th;
                                                                try {
                                                                    throw th5;
                                                                } catch (Throwable th12) {
                                                                    fczl.a(cnxiVar6, th5);
                                                                    throw th12;
                                                                }
                                                            }
                                                        } catch (Throwable th13) {
                                                            th = th13;
                                                        }
                                                    } catch (Throwable th14) {
                                                        th = th14;
                                                        th5 = th;
                                                        throw th5;
                                                    }
                                                } catch (Throwable th15) {
                                                    th = th15;
                                                    th5 = th;
                                                    throw th5;
                                                }
                                            } catch (Throwable th16) {
                                                th = th16;
                                                th5 = th;
                                                throw th5;
                                            }
                                        } catch (Throwable th17) {
                                            th = th17;
                                        }
                                    } catch (Throwable th18) {
                                        th5 = th18;
                                    }
                                } catch (Throwable th19) {
                                    th5 = th19;
                                }
                            } catch (SQLiteException e) {
                                e = e;
                                try {
                                    cqbd cqbdVarB = a.b();
                                    cqbdVarB.I("Database exception");
                                    cqbdVarB.A("batchId", coboVar3.c());
                                    cqbdVarB.A("syncId", coboVar3.d());
                                    cqbdVarB.s(e);
                                    r4 = r4;
                                    cnsxVar4 = cnsxVarB;
                                    i = H;
                                    str3 = r16;
                                    ?? r22 = cnsxVar4;
                                    int i4 = iA;
                                    int iF2 = fddu.f(i - 1, 0);
                                    Object obj = fdciVar.a;
                                    obj.getClass();
                                    Instant instant3 = (Instant) obj;
                                    if (cnxiVar6 == null) {
                                    }
                                    cnxh cnxhVar = new cnxh(instant3, cnxiVar6.a(), iF2, i4, r22);
                                    fczl.a(r4, null);
                                    cqbd cqbdVarC = a.c();
                                    cqbdVarC.I("Scan complete.");
                                    cqbdVarC.A("duration ms", cnxhVar.b);
                                    ArrayList arrayList = cnxfVar.a;
                                    cqbdVarC.y("smsToAdd", arrayList.size());
                                    ctz ctzVar2 = cnxfVar.b;
                                    cqbdVarC.y("mmsToAdd", ctzVar2.b());
                                    ArrayList arrayList2 = cnxfVar.d;
                                    cqbdVarC.y("messagesToDelete", arrayList2.size());
                                    instant2 = cnxhVar.a;
                                    cqbdVarC.A("lastTimestampMillis", instant2);
                                    cqbdVarC.A("batchId", coboVar3.c());
                                    cqbdVarC.A("syncId", coboVar3.d());
                                    HashSet hashSet = cnxfVar.e;
                                    str = str3;
                                    cqbdVarC.y(str, hashSet.size());
                                    cqbdVarC.r();
                                    cnrx cnrxVar = new cnrx();
                                    cnrxVar.d.addAll(arrayList2);
                                    cnrxVar.g.addAll(cnxfVar.g);
                                    cnrxVar.e.addAll(hashSet);
                                    cnqz.b(cnrxVar, arrayList, cnxfVar.c, ctzVar2, instant.toEpochMilli(), instant2.toEpochMilli());
                                    int i5 = cnxhVar.c;
                                    int size = cnrxVar.a.size() + cnrxVar.b.size() + cnrxVar.c.size();
                                    if (instant2.toEpochMilli() == Long.MIN_VALUE) {
                                    }
                                    cnxgVar = new cnxg(cnxuVar, cnrxVar, instant2.toEpochMilli() == -1, size, i5, instant2, cnxhVar.e, cnxhVar.d);
                                    closeable3 = closeable2;
                                    th4 = null;
                                    fczl.a(closeable3, th4);
                                    cnxuVar2 = cnxgVar.a;
                                    iOrdinal = cnxuVar2.ordinal();
                                    if (iOrdinal != 0) {
                                    }
                                    ekgb ekgbVar = ekgbVarR;
                                    cnrx cnrxVar2 = cnxgVar.b;
                                    Set set = cnrxVar2.e;
                                    int size2 = set.size();
                                    cnue cnueVar = (cnue) this.k.b();
                                    UUID uuidD = coboVar3.d();
                                    UUID uuidC = coboVar3.c();
                                    ArrayList arrayList3 = cnrxVar2.a;
                                    int size3 = arrayList3.size();
                                    ArrayList arrayList4 = cnrxVar2.b;
                                    int size4 = size3 + arrayList4.size();
                                    ArrayList arrayList5 = cnrxVar2.c;
                                    int size5 = arrayList5.size();
                                    ArrayList arrayList6 = cnrxVar2.d;
                                    int size6 = arrayList6.size();
                                    Set set2 = cnrxVar2.g;
                                    cnueVar.a(uuidD, uuidC, size4, size5, size6, set2.size(), size2, ekgbVar);
                                    if (cnxuVar2 != cnxu.a) {
                                    }
                                    fczl.a(cnxiVar5, null);
                                    return cnxtVar;
                                } catch (Throwable th20) {
                                    th = th20;
                                    cnxiVar4 = cnxiVar5;
                                    closeable = closeable2;
                                    cnsxVar = r4;
                                    th3 = th;
                                    cnsxVar2 = cnsxVar;
                                    cnxiVar2 = cnxiVar4;
                                    try {
                                        throw th3;
                                    } catch (Throwable th21) {
                                        try {
                                            fczl.a(cnsxVar2, th3);
                                            throw th21;
                                        } catch (Throwable th22) {
                                            th = th22;
                                            th2 = th;
                                            r7 = cnxiVar2;
                                            try {
                                                throw th2;
                                            } finally {
                                            }
                                        }
                                    }
                                }
                            } catch (Exception e2) {
                                e = e2;
                                ((ekrd) ((ekrd) b.j()).g(new cnxe(e)).h("com/google/android/apps/messaging/shared/telephony/forwardsync/syncengine/impl/ForwardSyncEngineImpl", "syncCursorPairScan", 390, "ForwardSyncEngineImpl.kt")).q("ForwardSyncEngineImpl: unexpected failure in scan");
                                r4 = r4;
                                cnsxVar4 = cnsxVarB;
                                i = H;
                                str3 = r16;
                                ?? r222 = cnsxVar4;
                                int i42 = iA;
                                int iF22 = fddu.f(i - 1, 0);
                                Object obj2 = fdciVar.a;
                                obj2.getClass();
                                Instant instant32 = (Instant) obj2;
                                if (cnxiVar6 == null) {
                                }
                                cnxh cnxhVar2 = new cnxh(instant32, cnxiVar6.a(), iF22, i42, r222);
                                fczl.a(r4, null);
                                cqbd cqbdVarC2 = a.c();
                                cqbdVarC2.I("Scan complete.");
                                cqbdVarC2.A("duration ms", cnxhVar2.b);
                                ArrayList arrayList7 = cnxfVar.a;
                                cqbdVarC2.y("smsToAdd", arrayList7.size());
                                ctz ctzVar22 = cnxfVar.b;
                                cqbdVarC2.y("mmsToAdd", ctzVar22.b());
                                ArrayList arrayList22 = cnxfVar.d;
                                cqbdVarC2.y("messagesToDelete", arrayList22.size());
                                instant2 = cnxhVar2.a;
                                cqbdVarC2.A("lastTimestampMillis", instant2);
                                cqbdVarC2.A("batchId", coboVar3.c());
                                cqbdVarC2.A("syncId", coboVar3.d());
                                HashSet hashSet2 = cnxfVar.e;
                                str = str3;
                                cqbdVarC2.y(str, hashSet2.size());
                                cqbdVarC2.r();
                                cnrx cnrxVar3 = new cnrx();
                                cnrxVar3.d.addAll(arrayList22);
                                cnrxVar3.g.addAll(cnxfVar.g);
                                cnrxVar3.e.addAll(hashSet2);
                                cnqz.b(cnrxVar3, arrayList7, cnxfVar.c, ctzVar22, instant.toEpochMilli(), instant2.toEpochMilli());
                                int i52 = cnxhVar2.c;
                                int size7 = cnrxVar3.a.size() + cnrxVar3.b.size() + cnrxVar3.c.size();
                                if (instant2.toEpochMilli() == Long.MIN_VALUE) {
                                }
                                cnxgVar = new cnxg(cnxuVar, cnrxVar3, instant2.toEpochMilli() == -1, size7, i52, instant2, cnxhVar2.e, cnxhVar2.d);
                                closeable3 = closeable2;
                                th4 = null;
                                fczl.a(closeable3, th4);
                                cnxuVar2 = cnxgVar.a;
                                iOrdinal = cnxuVar2.ordinal();
                                if (iOrdinal != 0) {
                                }
                                ekgb ekgbVar2 = ekgbVarR;
                                cnrx cnrxVar22 = cnxgVar.b;
                                Set set3 = cnrxVar22.e;
                                int size22 = set3.size();
                                cnue cnueVar2 = (cnue) this.k.b();
                                UUID uuidD2 = coboVar3.d();
                                UUID uuidC2 = coboVar3.c();
                                ArrayList arrayList32 = cnrxVar22.a;
                                int size32 = arrayList32.size();
                                ArrayList arrayList42 = cnrxVar22.b;
                                int size42 = size32 + arrayList42.size();
                                ArrayList arrayList52 = cnrxVar22.c;
                                int size52 = arrayList52.size();
                                ArrayList arrayList62 = cnrxVar22.d;
                                int size62 = arrayList62.size();
                                Set set22 = cnrxVar22.g;
                                cnueVar2.a(uuidD2, uuidC2, size42, size52, size62, set22.size(), size22, ekgbVar2);
                                if (cnxuVar2 != cnxu.a) {
                                }
                                fczl.a(cnxiVar5, null);
                                return cnxtVar;
                            }
                        } catch (Throwable th23) {
                            th3 = th23;
                            cnxiVar7 = cnxiVar8;
                            cnsxVar3 = r4;
                            closeable = H;
                            cnsxVar2 = cnsxVar3;
                            cnxiVar2 = cnxiVar7;
                            throw th3;
                        }
                    } catch (SQLiteException e3) {
                        e = e3;
                        str2 = "Unexpected BatchStatus [";
                        r4 = cnsxVarB;
                        cnxiVar5 = cnxiVar2;
                        closeable2 = H;
                        r16 = "messagesToMerge";
                        cnsxVarB = null;
                        iA = 0;
                        cnxiVar6 = null;
                        H = 0;
                    } catch (Exception e4) {
                        e = e4;
                        str2 = "Unexpected BatchStatus [";
                        r4 = cnsxVarB;
                        cnxiVar5 = cnxiVar2;
                        closeable2 = H;
                        r16 = "messagesToMerge";
                        cnsxVarB = null;
                        iA = 0;
                        cnxiVar6 = null;
                        H = 0;
                    } catch (Throwable th24) {
                        cnsxVar3 = cnsxVarB;
                        th3 = th24;
                        cnxiVar7 = cnxiVar2;
                        closeable = H;
                        cnsxVar2 = cnsxVar3;
                        cnxiVar2 = cnxiVar7;
                        throw th3;
                    }
                    ?? r2222 = cnsxVar4;
                    int i422 = iA;
                    int iF222 = fddu.f(i - 1, 0);
                    Object obj22 = fdciVar.a;
                    obj22.getClass();
                    Instant instant322 = (Instant) obj22;
                    if (cnxiVar6 == null) {
                        fdbq.c("scanTimer");
                        cnxiVar6 = null;
                    }
                    cnxh cnxhVar22 = new cnxh(instant322, cnxiVar6.a(), iF222, i422, r2222);
                    try {
                        fczl.a(r4, null);
                        cqbd cqbdVarC22 = a.c();
                        cqbdVarC22.I("Scan complete.");
                        cqbdVarC22.A("duration ms", cnxhVar22.b);
                        ArrayList arrayList72 = cnxfVar.a;
                        cqbdVarC22.y("smsToAdd", arrayList72.size());
                        ctz ctzVar222 = cnxfVar.b;
                        cqbdVarC22.y("mmsToAdd", ctzVar222.b());
                        ArrayList arrayList222 = cnxfVar.d;
                        cqbdVarC22.y("messagesToDelete", arrayList222.size());
                        instant2 = cnxhVar22.a;
                        cqbdVarC22.A("lastTimestampMillis", instant2);
                        cqbdVarC22.A("batchId", coboVar3.c());
                        cqbdVarC22.A("syncId", coboVar3.d());
                        HashSet hashSet22 = cnxfVar.e;
                        str = str3;
                        cqbdVarC22.y(str, hashSet22.size());
                        cqbdVarC22.r();
                        cnrx cnrxVar32 = new cnrx();
                        cnrxVar32.d.addAll(arrayList222);
                        cnrxVar32.g.addAll(cnxfVar.g);
                        cnrxVar32.e.addAll(hashSet22);
                        cnqz.b(cnrxVar32, arrayList72, cnxfVar.c, ctzVar222, instant.toEpochMilli(), instant2.toEpochMilli());
                        int i522 = cnxhVar22.c;
                        int size72 = cnrxVar32.a.size() + cnrxVar32.b.size() + cnrxVar32.c.size();
                        if (instant2.toEpochMilli() == Long.MIN_VALUE) {
                            try {
                                cnxuVar = cnxu.c;
                            } catch (Throwable th25) {
                                th2 = th25;
                                r7 = cnxiVar5;
                                closeable = closeable2;
                                throw th2;
                            }
                        } else {
                            cnxuVar = cnxu.a;
                        }
                        cnxgVar = new cnxg(cnxuVar, cnrxVar32, instant2.toEpochMilli() == -1, size72, i522, instant2, cnxhVar22.e, cnxhVar22.d);
                        closeable3 = closeable2;
                        th4 = null;
                        fczl.a(closeable3, th4);
                        cnxuVar2 = cnxgVar.a;
                        iOrdinal = cnxuVar2.ordinal();
                        if (iOrdinal != 0) {
                            int i6 = ekgb.d;
                            ekgbVarR = ekoe.a;
                            ekgbVarR.getClass();
                        } else if (iOrdinal == 2) {
                            ekgbVarR = ekgb.r(enqm.CURSOR_SCAN_FAILED);
                            ekgbVarR.getClass();
                        } else if (iOrdinal == 3) {
                            ekgbVarR = ekgb.r(enqm.BUGLE_NOT_DEFAULT_SMS_APP);
                            ekgbVarR.getClass();
                        } else {
                            if (iOrdinal != 4) {
                                throw new IllegalStateException(str2 + cnxgVar.a.name() + "]");
                            }
                            ekgbVarR = ekgb.r(enqm.MISSING_PERMISSIONS);
                            ekgbVarR.getClass();
                        }
                        ekgb ekgbVar22 = ekgbVarR;
                        cnrx cnrxVar222 = cnxgVar.b;
                        Set set32 = cnrxVar222.e;
                        int size222 = set32.size();
                        cnue cnueVar22 = (cnue) this.k.b();
                        UUID uuidD22 = coboVar3.d();
                        UUID uuidC22 = coboVar3.c();
                        ArrayList arrayList322 = cnrxVar222.a;
                        int size322 = arrayList322.size();
                        ArrayList arrayList422 = cnrxVar222.b;
                        int size422 = size322 + arrayList422.size();
                        ArrayList arrayList522 = cnrxVar222.c;
                        int size522 = arrayList522.size();
                        ArrayList arrayList622 = cnrxVar222.d;
                        int size622 = arrayList622.size();
                        Set set222 = cnrxVar222.g;
                        cnueVar22.a(uuidD22, uuidC22, size422, size522, size622, set222.size(), size222, ekgbVar22);
                        if (cnxuVar2 != cnxu.a) {
                            eieu eieuVarH = eiiy.h("ForwardSyncEngineImpl#update");
                            try {
                                if (cnrxVar222.a() > 0) {
                                    dzub dzubVarD = this.m.d();
                                    dzubVarD.getClass();
                                    cnxi cnxiVar11 = new cnxi(this.l);
                                    try {
                                        ((cntz) this.h.b()).a(arrayList322, arrayList422, arrayList522, arrayList622, set32, set222).e();
                                        fczl.a(cnxiVar11, null);
                                        this.m.f(dzubVarD, new dzfh("ForwardSyncEngineImpl#SyncBatch.update"), null, dzua.SUCCESS);
                                        cqbd cqbdVarC3 = a.c();
                                        cqbdVarC3.I("Updated local database.");
                                        cnrx cnrxVar4 = cnxgVar.b;
                                        cqbdVarC3.y("added SMS", cnrxVar4.a.size());
                                        cqbdVarC3.y("added MMS", cnrxVar4.b.size());
                                        cqbdVarC3.y("added RCS", cnrxVar4.c.size());
                                        cqbdVarC3.y("deleted Messages", cnrxVar4.d.size());
                                        cqbdVarC3.y("moved threads", cnrxVar4.g.size());
                                        cqbdVarC3.A("transactionTime", cnxiVar11.a());
                                        cqbdVarC3.A("batchId", coboVar3.c());
                                        cqbdVarC3.A("syncId", coboVar3.d());
                                        cqbdVarC3.y(str, cnrxVar4.e.size());
                                        cqbdVarC3.r();
                                        ((bxlc) this.i.b()).h("ForwardSyncEngineImpl");
                                        cnxjVar = new cnxj(cnxu.a, cnxiVar11.a());
                                    } finally {
                                    }
                                } else {
                                    cqbd cqbdVarC4 = a.c();
                                    cqbdVarC4.I("No local database updates to make.");
                                    cqbdVarC4.A("batchId", coboVar3.c());
                                    cqbdVarC4.A("syncId", coboVar3.d());
                                    cqbdVarC4.r();
                                    if (!((cmqf) this.d.b()).s()) {
                                        ((bxlc) this.i.b()).c();
                                    }
                                    cnxu cnxuVar3 = cnxu.a;
                                    Duration duration = Duration.ZERO;
                                    duration.getClass();
                                    cnxjVar = new cnxj(cnxuVar3, duration);
                                }
                                fczl.a(eieuVarH, null);
                                cnxtVar = new cnxt(cnxjVar.a, cnxgVar.c, cnxgVar.f, cnxgVar.e, cnxgVar.d, cnxjVar.b, cnxiVar3.a(), cnxgVar.g, cnxgVar.h);
                            } finally {
                            }
                        } else {
                            cnxtVar = new cnxt(cnxuVar2, cnxiVar3.a(), 446);
                        }
                        fczl.a(cnxiVar5, null);
                        return cnxtVar;
                    } catch (Throwable th26) {
                        th = th26;
                        cnxiVar2 = cnxiVar5;
                        closeable = closeable2;
                        th2 = th;
                        r7 = cnxiVar2;
                        throw th2;
                    }
                }
                cnxgVar = new cnxg(cnxu.e);
            }
            fczl.a(closeable3, th4);
            cnxuVar2 = cnxgVar.a;
            iOrdinal = cnxuVar2.ordinal();
            if (iOrdinal != 0) {
            }
            ekgb ekgbVar222 = ekgbVarR;
            cnrx cnrxVar2222 = cnxgVar.b;
            Set set322 = cnrxVar2222.e;
            int size2222 = set322.size();
            cnue cnueVar222 = (cnue) this.k.b();
            UUID uuidD222 = coboVar3.d();
            UUID uuidC222 = coboVar3.c();
            ArrayList arrayList3222 = cnrxVar2222.a;
            int size3222 = arrayList3222.size();
            ArrayList arrayList4222 = cnrxVar2222.b;
            int size4222 = size3222 + arrayList4222.size();
            ArrayList arrayList5222 = cnrxVar2222.c;
            int size5222 = arrayList5222.size();
            ArrayList arrayList6222 = cnrxVar2222.d;
            int size6222 = arrayList6222.size();
            Set set2222 = cnrxVar2222.g;
            cnueVar222.a(uuidD222, uuidC222, size4222, size5222, size6222, set2222.size(), size2222, ekgbVar222);
            if (cnxuVar2 != cnxu.a) {
            }
            fczl.a(cnxiVar5, null);
            return cnxtVar;
        } catch (Throwable th27) {
            th = th27;
            r7 = cnxiVar5;
            th = th;
            throw th;
        }
        str2 = "Unexpected BatchStatus [";
        coboVar3 = coboVar2;
        cnxiVar3 = cnxiVar;
        cnxiVar5 = cnxiVar2;
        closeable3 = H;
        th4 = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // defpackage.cnxb
    public final boolean c(Instant instant, Instant instant2) throws IOException {
        instant.getClass();
        instant2.getClass();
        cnsx cnsxVarA = ((cnsy) this.c.b()).a(instant.toEpochMilli(), instant2.toEpochMilli());
        try {
            boolean zJ = cnsxVarA.j();
            fczl.a(cnsxVarA, null);
            return zJ;
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cnxb
    public final Object d(cnyz cnyzVar) throws IOException {
        int iE;
        int iA = cobq.a(cnyzVar) - 1;
        if (iA == 0) {
            Instant instant = Instant.EPOCH;
            instant.getClass();
            iE = e(instant);
        } else if (iA != 1) {
            iE = cobt.a(cnyzVar).size();
        } else {
            evvp evvpVar = (cnyzVar.c == 4 ? (cnyr) cnyzVar.d : cnyr.a).c;
            if (evvpVar == null) {
                evvpVar = evvp.a;
            }
            Instant instantD = evwz.d(evvpVar);
            instantD.getClass();
            iE = e(instantD);
        }
        return new Integer(iE);
    }
}
