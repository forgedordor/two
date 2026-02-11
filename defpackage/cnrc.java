package defpackage;

import android.content.Context;
import android.database.sqlite.SQLiteException;
import com.google.android.apps.messaging.R;
import j$.time.Duration;
import j$.time.Instant;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.ArrayList;
import java.util.Set;
import java.util.UUID;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cnrc extends cayv {
    private final Context a;
    private final fcsu b;
    private final fcsu c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cnrc(Context context, fcsu fcsuVar, fcsu fcsuVar2) {
        this.a = context;
        this.b = fcsuVar;
        this.c = fcsuVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv, defpackage.cazg
    public final caya a() {
        caze cazeVarA = cnrt.a();
        caxz caxzVarL = caya.l();
        caxzVarL.c(((Integer) cnrt.a.e()).intValue());
        caxzVarL.b(cazeVarA);
        if (caze.FOREGROUND_SERVICE.equals(cazeVarA)) {
            ((caxk) caxzVarL).b = ((cgbn) this.b.b()).c(this.a.getString(R.string.forward_sync_foreground_notification_text));
        }
        return caxzVarL.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final eieu b() {
        return eiiy.k("ForwardSyncBatchWorkItemHandler");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final evuo d() {
        return cnre.a.getParserForType();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv
    protected final /* bridge */ /* synthetic */ eiju j(cayy cayyVar, evuh evuhVar) {
        final cnre cnreVar = (cnre) evuhVar;
        final cnqz cnqzVar = (cnqz) this.c.b();
        if (((Boolean) ((cczi) cmqf.a.get()).e()).booleanValue()) {
            cnqz.a.p("Legacy Forward Sync cannot start: sync redesign is enabled.");
            ((cnvb) cnqzVar.n.b()).b(cnru.b(cnreVar.i), enqm.REDESIGN_ENABLED_DURING_EXECUTION);
            return eijx.e(cbcw.i());
        }
        if (!((asfb) cnqzVar.s.b()).a() || ((crma) cnqzVar.r.b()).j()) {
            return ((cmqf) cnqzVar.j.b()).d().h(new ejvr() { // from class: cnqx
                /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION] complete} */
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                /* JADX DEBUG: Failed to insert an additional move for type inference into block B:108:0x0354 */
                /* JADX DEBUG: Failed to insert an additional move for type inference into block B:83:0x0293 */
                /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
                /* JADX DEBUG: Type inference failed for r10v16. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
                /* JADX DEBUG: Type inference failed for r10v18. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
                /* JADX DEBUG: Type inference failed for r2v15. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
                /* JADX DEBUG: Type inference failed for r3v4. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
                /* JADX DEBUG: Type inference failed for r3v7. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
                /* JADX DEBUG: Type inference failed for r4v16. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
                /* JADX DEBUG: Type inference failed for r4v20. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
                /* JADX DEBUG: Type inference failed for r5v20. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
                /* JADX DEBUG: Type inference failed for r6v10. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
                /* JADX DEBUG: Type inference failed for r6v16. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
                /* JADX DEBUG: Type inference failed for r6v18. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:121:0x03db  */
                /* JADX WARN: Removed duplicated region for block: B:122:0x044e  */
                /* JADX WARN: Type inference failed for: r19v21 */
                /* JADX WARN: Type inference failed for: r19v4, types: [cogw] */
                /* JADX WARN: Type inference failed for: r19v5 */
                /* JADX WARN: Type inference failed for: r19v6, types: [cnsx] */
                /* JADX WARN: Type inference failed for: r19v7, types: [cnsx] */
                /* JADX WARN: Type inference failed for: r19v8 */
                @Override // defpackage.ejvr
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object apply(Object obj) throws Throwable {
                    long j;
                    final int i;
                    String str;
                    UUID uuid;
                    String str2;
                    ArrayList arrayList;
                    ArrayList arrayList2;
                    ctz ctzVar;
                    UUID uuid2;
                    cnrx cnrxVar;
                    long j2;
                    long j3;
                    fcsu fcsuVar;
                    final long j4;
                    long j5;
                    UUID uuid3;
                    long jA;
                    Throwable th;
                    cnsx cnsxVar;
                    long j6;
                    ctz ctzVar2;
                    String str3;
                    UUID uuid4;
                    cnrx cnrxVar2;
                    long j7;
                    long j8;
                    int iA;
                    int iD;
                    cqbd cqbdVarA;
                    long jLongValue = ((Long) obj).longValue();
                    cnqz cnqzVar2 = cnqzVar;
                    cogw cogwVar = cnqzVar2.d;
                    Instant instantF = cogwVar.f();
                    int iIntValue = ((Integer) cnrt.e.e()).intValue();
                    int iIntValue2 = ((Integer) cnrt.g.e()).intValue();
                    int iIntValue3 = ((Integer) cnrt.f.e()).intValue();
                    ejyb.d(iIntValue2 <= iIntValue3, iIntValue2, iIntValue3);
                    cnre cnreVar2 = cnreVar;
                    evvp evvpVar = cnreVar2.c;
                    if (evvpVar == null) {
                        evvpVar = evvp.a;
                    }
                    long jA2 = evxc.a(evvpVar);
                    evvp evvpVar2 = cnreVar2.d;
                    if (evvpVar2 == null) {
                        evvpVar2 = evvp.a;
                    }
                    long jA3 = evxc.a(evvpVar2);
                    evvp evvpVar3 = cnreVar2.e;
                    if (evvpVar3 == null) {
                        evvpVar3 = evvp.a;
                    }
                    final long jA4 = evxc.a(evvpVar3);
                    int i2 = cnreVar2.g;
                    final enqq enqqVarB = enqq.b(cnreVar2.h);
                    UUID uuidB = cnru.b(cnreVar2.j);
                    UUID uuidB2 = cnru.b(cnreVar2.i);
                    int iMax = Math.max(iIntValue2, Math.min(cnreVar2.f, iIntValue3));
                    cqce cqceVar = cnqz.a;
                    cqbd cqbdVarC = cqceVar.c();
                    cqbdVarC.I("Starting batch for messages.");
                    cqbdVarC.z("lowerBoundTimeMillis", jA2);
                    cqbdVarC.z("upperBoundTimeMillis", jA3);
                    cqbdVarC.y("maxMessagesToUpdate", iMax);
                    final int i3 = iMax;
                    cqbdVarC.y("maxMessagesToScan", iIntValue);
                    cqbdVarC.A("batchId", uuidB);
                    cqbdVarC.A("syncId", uuidB2);
                    cczi ccziVar = avos.a;
                    cqbdVarC.A("bugle_conversation_matching", ccziVar.e());
                    cqbdVarC.z("firstFullSyncStartTimestamp", jLongValue);
                    cqbdVarC.y("syncReason", cnreVar2.h);
                    cqbdVarC.r();
                    cmsk cmskVar = cnqzVar2.o;
                    cmskVar.b();
                    cnrx cnrxVar3 = new cnrx();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    ctz ctzVar3 = new ctz();
                    ArrayList arrayList5 = new ArrayList();
                    if (((crmx) cnqzVar2.i.b()).G() && ((cmqf) cnqzVar2.j.b()).w(jA3)) {
                        cnsx cnsxVarA = ((cnsy) cnqzVar2.h.b()).a(jA2, jA3);
                        ?? r19 = cogwVar;
                        try {
                            try {
                                try {
                                    ArrayList arrayList6 = cnrxVar3.d;
                                    Set set = cnrxVar3.e;
                                    Set set2 = cnrxVar3.g;
                                    long jA5 = r19.a();
                                    try {
                                        cnsxVarA.i(i2);
                                        cnsxVar = cnsxVarA;
                                        try {
                                            iA = cnsxVar.a();
                                            try {
                                                iD = cnsxVar.d();
                                                cqbdVarA = cqceVar.a();
                                                cqbdVarA.I("Scanning cursors.");
                                                cqbdVarA.y("localTotal", iA);
                                                cqbdVarA.y("remoteTotal", iD);
                                                j6 = jLongValue;
                                            } catch (SQLiteException e) {
                                                e = e;
                                                j6 = jLongValue;
                                            } catch (Exception e2) {
                                                e = e2;
                                                j6 = jLongValue;
                                            }
                                        } catch (SQLiteException e3) {
                                            e = e3;
                                            j6 = jLongValue;
                                            j = jA3;
                                            i = i2;
                                            ctzVar2 = ctzVar3;
                                            str3 = "batchId";
                                            str = "syncId";
                                            uuid4 = uuidB2;
                                            cnrxVar2 = cnrxVar3;
                                            j7 = jA2;
                                            cqbd cqbdVarB = cnqz.a.b();
                                            cqbdVarB.I("Database exception");
                                            cqbdVarB.A(str3, uuidB);
                                            cqbdVarB.A(str, uuid4);
                                            cqbdVarB.s(e);
                                            cnsxVar.close();
                                            j8 = Long.MIN_VALUE;
                                            long jA6 = cnqzVar2.d.a();
                                            cqbd cqbdVarA2 = cnqz.a.a();
                                            cqbdVarA2.I("Scan completes.");
                                            cqbdVarA2.z("duration ms", jA6 - jA5);
                                            cqbdVarA2.y("smsToAdd", arrayList3.size());
                                            cqbdVarA2.y("mmsToAdd", ctzVar2.b());
                                            cqbdVarA2.y("messagesToDelete", arrayList6.size());
                                            cqbdVarA2.z("lastTimestampMillis", j8);
                                            cqbdVarA2.A(str3, uuidB);
                                            cqbdVarA2.A(str, uuid4);
                                            cqbdVarA2.y("messagesToMerge", set.size());
                                            cqbdVarA2.r();
                                            cnsxVar.close();
                                            j3 = j8;
                                            uuid = uuidB;
                                            ctzVar = ctzVar2;
                                            arrayList2 = arrayList4;
                                            cnrxVar = cnrxVar2;
                                            j2 = j7;
                                            str2 = str3;
                                            uuid2 = uuid4;
                                            arrayList = arrayList3;
                                            jLongValue = j6;
                                            cnqz.b(cnrxVar, arrayList, arrayList2, ctzVar, jLongValue, j3);
                                            long j9 = j3;
                                            ekgb ekgbVarN = ekgb.n(arrayList5);
                                            ArrayList arrayList7 = cnrxVar.b;
                                            ArrayList arrayList8 = cnrxVar.a;
                                            int size = arrayList7.size() + arrayList8.size();
                                            ArrayList arrayList9 = cnrxVar.c;
                                            ArrayList arrayList10 = cnrxVar.d;
                                            Set set3 = cnrxVar.g;
                                            Set set4 = cnrxVar.e;
                                            final UUID uuid5 = uuid2;
                                            UUID uuid6 = uuid;
                                            ((cnue) cnqzVar2.l.b()).a(uuid5, uuid6, size, arrayList9.size(), arrayList10.size(), set3.size(), set4.size(), ekgbVarN);
                                            fcsuVar = cnqzVar2.j;
                                            j4 = j;
                                            if (!((cmqf) fcsuVar.b()).w(j4)) {
                                            }
                                        } catch (Exception e4) {
                                            e = e4;
                                            j6 = jLongValue;
                                            j = jA3;
                                            i = i2;
                                            ctzVar2 = ctzVar3;
                                            str3 = "batchId";
                                            str = "syncId";
                                            uuid4 = uuidB2;
                                            cnrxVar2 = cnrxVar3;
                                            j7 = jA2;
                                            cqaz.p("ForwardSyncBatchExecutor: unexpected failure in scan", e);
                                            cnsxVar.close();
                                            j8 = Long.MIN_VALUE;
                                            long jA62 = cnqzVar2.d.a();
                                            cqbd cqbdVarA22 = cnqz.a.a();
                                            cqbdVarA22.I("Scan completes.");
                                            cqbdVarA22.z("duration ms", jA62 - jA5);
                                            cqbdVarA22.y("smsToAdd", arrayList3.size());
                                            cqbdVarA22.y("mmsToAdd", ctzVar2.b());
                                            cqbdVarA22.y("messagesToDelete", arrayList6.size());
                                            cqbdVarA22.z("lastTimestampMillis", j8);
                                            cqbdVarA22.A(str3, uuidB);
                                            cqbdVarA22.A(str, uuid4);
                                            cqbdVarA22.y("messagesToMerge", set.size());
                                            cqbdVarA22.r();
                                            cnsxVar.close();
                                            j3 = j8;
                                            uuid = uuidB;
                                            ctzVar = ctzVar2;
                                            arrayList2 = arrayList4;
                                            cnrxVar = cnrxVar2;
                                            j2 = j7;
                                            str2 = str3;
                                            uuid2 = uuid4;
                                            arrayList = arrayList3;
                                            jLongValue = j6;
                                            cnqz.b(cnrxVar, arrayList, arrayList2, ctzVar, jLongValue, j3);
                                            long j92 = j3;
                                            ekgb ekgbVarN2 = ekgb.n(arrayList5);
                                            ArrayList arrayList72 = cnrxVar.b;
                                            ArrayList arrayList82 = cnrxVar.a;
                                            int size2 = arrayList72.size() + arrayList82.size();
                                            ArrayList arrayList92 = cnrxVar.c;
                                            ArrayList arrayList102 = cnrxVar.d;
                                            Set set32 = cnrxVar.g;
                                            Set set42 = cnrxVar.e;
                                            final UUID uuid52 = uuid2;
                                            UUID uuid62 = uuid;
                                            ((cnue) cnqzVar2.l.b()).a(uuid52, uuid62, size2, arrayList92.size(), arrayList102.size(), set32.size(), set42.size(), ekgbVarN2);
                                            fcsuVar = cnqzVar2.j;
                                            j4 = j;
                                            if (!((cmqf) fcsuVar.b()).w(j4)) {
                                            }
                                        }
                                        try {
                                            cqbdVarA.y("maxMessagesToUpdate", i3);
                                            cqbdVarA.y("maxMessagesToScan", iIntValue);
                                            str3 = "batchId";
                                            try {
                                                cqbdVarA.A(str3, uuidB);
                                                str = "syncId";
                                                uuid4 = uuidB2;
                                                try {
                                                    cqbdVarA.A(str, uuid4);
                                                    cqbdVarA.r();
                                                    j = jA3;
                                                    i = i2;
                                                    try {
                                                        long jK = cnsxVar.k(iIntValue, i3, arrayList3, arrayList4, ctzVar3, arrayList6, set, set2, cmskVar, arrayList5);
                                                        i3 = i3;
                                                        set = set;
                                                        arrayList6 = arrayList6;
                                                        cnsxVar = cnsxVar;
                                                        ctzVar2 = ctzVar3;
                                                        try {
                                                            int iC = cnsxVar.c();
                                                            int iF = cnsxVar.f();
                                                            cnrxVar2 = cnrxVar3;
                                                            try {
                                                                cqbd cqbdVarA3 = cqceVar.a();
                                                                j7 = jA2;
                                                                try {
                                                                    cqbdVarA3.I("Scanned cursors.");
                                                                    cqbdVarA3.y("localPos", iC);
                                                                    cqbdVarA3.y("localTotal", iA);
                                                                    cqbdVarA3.y("remotePos", iF);
                                                                    cqbdVarA3.y("remoteTotal", iD);
                                                                    cqbdVarA3.A(str3, uuidB);
                                                                    cqbdVarA3.A(str, uuid4);
                                                                    cqbdVarA3.r();
                                                                    ((cmqj) cnqzVar2.f.b()).H(ctzVar2);
                                                                    if (((Boolean) ccziVar.e()).booleanValue()) {
                                                                        cnqzVar2.d(ctzVar2);
                                                                    } else {
                                                                        cnqzVar2.c(ctzVar2, cmskVar);
                                                                    }
                                                                    cnsxVar.close();
                                                                    j8 = jK;
                                                                } catch (SQLiteException e5) {
                                                                    e = e5;
                                                                    cqbd cqbdVarB2 = cnqz.a.b();
                                                                    cqbdVarB2.I("Database exception");
                                                                    cqbdVarB2.A(str3, uuidB);
                                                                    cqbdVarB2.A(str, uuid4);
                                                                    cqbdVarB2.s(e);
                                                                    cnsxVar.close();
                                                                    j8 = Long.MIN_VALUE;
                                                                    long jA622 = cnqzVar2.d.a();
                                                                    cqbd cqbdVarA222 = cnqz.a.a();
                                                                    cqbdVarA222.I("Scan completes.");
                                                                    cqbdVarA222.z("duration ms", jA622 - jA5);
                                                                    cqbdVarA222.y("smsToAdd", arrayList3.size());
                                                                    cqbdVarA222.y("mmsToAdd", ctzVar2.b());
                                                                    cqbdVarA222.y("messagesToDelete", arrayList6.size());
                                                                    cqbdVarA222.z("lastTimestampMillis", j8);
                                                                    cqbdVarA222.A(str3, uuidB);
                                                                    cqbdVarA222.A(str, uuid4);
                                                                    cqbdVarA222.y("messagesToMerge", set.size());
                                                                    cqbdVarA222.r();
                                                                    cnsxVar.close();
                                                                    j3 = j8;
                                                                    uuid = uuidB;
                                                                    ctzVar = ctzVar2;
                                                                    arrayList2 = arrayList4;
                                                                    cnrxVar = cnrxVar2;
                                                                    j2 = j7;
                                                                    str2 = str3;
                                                                    uuid2 = uuid4;
                                                                    arrayList = arrayList3;
                                                                    jLongValue = j6;
                                                                    cnqz.b(cnrxVar, arrayList, arrayList2, ctzVar, jLongValue, j3);
                                                                    long j922 = j3;
                                                                    ekgb ekgbVarN22 = ekgb.n(arrayList5);
                                                                    ArrayList arrayList722 = cnrxVar.b;
                                                                    ArrayList arrayList822 = cnrxVar.a;
                                                                    int size22 = arrayList722.size() + arrayList822.size();
                                                                    ArrayList arrayList922 = cnrxVar.c;
                                                                    ArrayList arrayList1022 = cnrxVar.d;
                                                                    Set set322 = cnrxVar.g;
                                                                    Set set422 = cnrxVar.e;
                                                                    final UUID uuid522 = uuid2;
                                                                    UUID uuid622 = uuid;
                                                                    ((cnue) cnqzVar2.l.b()).a(uuid522, uuid622, size22, arrayList922.size(), arrayList1022.size(), set322.size(), set422.size(), ekgbVarN22);
                                                                    fcsuVar = cnqzVar2.j;
                                                                    j4 = j;
                                                                    if (!((cmqf) fcsuVar.b()).w(j4)) {
                                                                    }
                                                                } catch (Exception e6) {
                                                                    e = e6;
                                                                    cqaz.p("ForwardSyncBatchExecutor: unexpected failure in scan", e);
                                                                    cnsxVar.close();
                                                                    j8 = Long.MIN_VALUE;
                                                                    long jA6222 = cnqzVar2.d.a();
                                                                    cqbd cqbdVarA2222 = cnqz.a.a();
                                                                    cqbdVarA2222.I("Scan completes.");
                                                                    cqbdVarA2222.z("duration ms", jA6222 - jA5);
                                                                    cqbdVarA2222.y("smsToAdd", arrayList3.size());
                                                                    cqbdVarA2222.y("mmsToAdd", ctzVar2.b());
                                                                    cqbdVarA2222.y("messagesToDelete", arrayList6.size());
                                                                    cqbdVarA2222.z("lastTimestampMillis", j8);
                                                                    cqbdVarA2222.A(str3, uuidB);
                                                                    cqbdVarA2222.A(str, uuid4);
                                                                    cqbdVarA2222.y("messagesToMerge", set.size());
                                                                    cqbdVarA2222.r();
                                                                    cnsxVar.close();
                                                                    j3 = j8;
                                                                    uuid = uuidB;
                                                                    ctzVar = ctzVar2;
                                                                    arrayList2 = arrayList4;
                                                                    cnrxVar = cnrxVar2;
                                                                    j2 = j7;
                                                                    str2 = str3;
                                                                    uuid2 = uuid4;
                                                                    arrayList = arrayList3;
                                                                    jLongValue = j6;
                                                                    cnqz.b(cnrxVar, arrayList, arrayList2, ctzVar, jLongValue, j3);
                                                                    long j9222 = j3;
                                                                    ekgb ekgbVarN222 = ekgb.n(arrayList5);
                                                                    ArrayList arrayList7222 = cnrxVar.b;
                                                                    ArrayList arrayList8222 = cnrxVar.a;
                                                                    int size222 = arrayList7222.size() + arrayList8222.size();
                                                                    ArrayList arrayList9222 = cnrxVar.c;
                                                                    ArrayList arrayList10222 = cnrxVar.d;
                                                                    Set set3222 = cnrxVar.g;
                                                                    Set set4222 = cnrxVar.e;
                                                                    final UUID uuid5222 = uuid2;
                                                                    UUID uuid6222 = uuid;
                                                                    ((cnue) cnqzVar2.l.b()).a(uuid5222, uuid6222, size222, arrayList9222.size(), arrayList10222.size(), set3222.size(), set4222.size(), ekgbVarN222);
                                                                    fcsuVar = cnqzVar2.j;
                                                                    j4 = j;
                                                                    if (!((cmqf) fcsuVar.b()).w(j4)) {
                                                                    }
                                                                }
                                                            } catch (SQLiteException e7) {
                                                                e = e7;
                                                                j7 = jA2;
                                                                cqbd cqbdVarB22 = cnqz.a.b();
                                                                cqbdVarB22.I("Database exception");
                                                                cqbdVarB22.A(str3, uuidB);
                                                                cqbdVarB22.A(str, uuid4);
                                                                cqbdVarB22.s(e);
                                                                cnsxVar.close();
                                                                j8 = Long.MIN_VALUE;
                                                                long jA62222 = cnqzVar2.d.a();
                                                                cqbd cqbdVarA22222 = cnqz.a.a();
                                                                cqbdVarA22222.I("Scan completes.");
                                                                cqbdVarA22222.z("duration ms", jA62222 - jA5);
                                                                cqbdVarA22222.y("smsToAdd", arrayList3.size());
                                                                cqbdVarA22222.y("mmsToAdd", ctzVar2.b());
                                                                cqbdVarA22222.y("messagesToDelete", arrayList6.size());
                                                                cqbdVarA22222.z("lastTimestampMillis", j8);
                                                                cqbdVarA22222.A(str3, uuidB);
                                                                cqbdVarA22222.A(str, uuid4);
                                                                cqbdVarA22222.y("messagesToMerge", set.size());
                                                                cqbdVarA22222.r();
                                                                cnsxVar.close();
                                                                j3 = j8;
                                                                uuid = uuidB;
                                                                ctzVar = ctzVar2;
                                                                arrayList2 = arrayList4;
                                                                cnrxVar = cnrxVar2;
                                                                j2 = j7;
                                                                str2 = str3;
                                                                uuid2 = uuid4;
                                                                arrayList = arrayList3;
                                                                jLongValue = j6;
                                                                cnqz.b(cnrxVar, arrayList, arrayList2, ctzVar, jLongValue, j3);
                                                                long j92222 = j3;
                                                                ekgb ekgbVarN2222 = ekgb.n(arrayList5);
                                                                ArrayList arrayList72222 = cnrxVar.b;
                                                                ArrayList arrayList82222 = cnrxVar.a;
                                                                int size2222 = arrayList72222.size() + arrayList82222.size();
                                                                ArrayList arrayList92222 = cnrxVar.c;
                                                                ArrayList arrayList102222 = cnrxVar.d;
                                                                Set set32222 = cnrxVar.g;
                                                                Set set42222 = cnrxVar.e;
                                                                final UUID uuid52222 = uuid2;
                                                                UUID uuid62222 = uuid;
                                                                ((cnue) cnqzVar2.l.b()).a(uuid52222, uuid62222, size2222, arrayList92222.size(), arrayList102222.size(), set32222.size(), set42222.size(), ekgbVarN2222);
                                                                fcsuVar = cnqzVar2.j;
                                                                j4 = j;
                                                                if (!((cmqf) fcsuVar.b()).w(j4)) {
                                                                }
                                                            } catch (Exception e8) {
                                                                e = e8;
                                                                j7 = jA2;
                                                                cqaz.p("ForwardSyncBatchExecutor: unexpected failure in scan", e);
                                                                cnsxVar.close();
                                                                j8 = Long.MIN_VALUE;
                                                                long jA622222 = cnqzVar2.d.a();
                                                                cqbd cqbdVarA222222 = cnqz.a.a();
                                                                cqbdVarA222222.I("Scan completes.");
                                                                cqbdVarA222222.z("duration ms", jA622222 - jA5);
                                                                cqbdVarA222222.y("smsToAdd", arrayList3.size());
                                                                cqbdVarA222222.y("mmsToAdd", ctzVar2.b());
                                                                cqbdVarA222222.y("messagesToDelete", arrayList6.size());
                                                                cqbdVarA222222.z("lastTimestampMillis", j8);
                                                                cqbdVarA222222.A(str3, uuidB);
                                                                cqbdVarA222222.A(str, uuid4);
                                                                cqbdVarA222222.y("messagesToMerge", set.size());
                                                                cqbdVarA222222.r();
                                                                cnsxVar.close();
                                                                j3 = j8;
                                                                uuid = uuidB;
                                                                ctzVar = ctzVar2;
                                                                arrayList2 = arrayList4;
                                                                cnrxVar = cnrxVar2;
                                                                j2 = j7;
                                                                str2 = str3;
                                                                uuid2 = uuid4;
                                                                arrayList = arrayList3;
                                                                jLongValue = j6;
                                                                cnqz.b(cnrxVar, arrayList, arrayList2, ctzVar, jLongValue, j3);
                                                                long j922222 = j3;
                                                                ekgb ekgbVarN22222 = ekgb.n(arrayList5);
                                                                ArrayList arrayList722222 = cnrxVar.b;
                                                                ArrayList arrayList822222 = cnrxVar.a;
                                                                int size22222 = arrayList722222.size() + arrayList822222.size();
                                                                ArrayList arrayList922222 = cnrxVar.c;
                                                                ArrayList arrayList1022222 = cnrxVar.d;
                                                                Set set322222 = cnrxVar.g;
                                                                Set set422222 = cnrxVar.e;
                                                                final UUID uuid522222 = uuid2;
                                                                UUID uuid622222 = uuid;
                                                                ((cnue) cnqzVar2.l.b()).a(uuid522222, uuid622222, size22222, arrayList922222.size(), arrayList1022222.size(), set322222.size(), set422222.size(), ekgbVarN22222);
                                                                fcsuVar = cnqzVar2.j;
                                                                j4 = j;
                                                                if (!((cmqf) fcsuVar.b()).w(j4)) {
                                                                }
                                                            }
                                                        } catch (SQLiteException e9) {
                                                            e = e9;
                                                            cnrxVar2 = cnrxVar3;
                                                        } catch (Exception e10) {
                                                            e = e10;
                                                            cnrxVar2 = cnrxVar3;
                                                        }
                                                    } catch (SQLiteException e11) {
                                                        e = e11;
                                                        j7 = jA2;
                                                        i3 = i3;
                                                        set = set;
                                                        arrayList6 = arrayList6;
                                                        cnsxVar = cnsxVar;
                                                        ctzVar2 = ctzVar3;
                                                        cnrxVar2 = cnrxVar3;
                                                    } catch (Exception e12) {
                                                        e = e12;
                                                        j7 = jA2;
                                                        i3 = i3;
                                                        set = set;
                                                        arrayList6 = arrayList6;
                                                        cnsxVar = cnsxVar;
                                                        ctzVar2 = ctzVar3;
                                                        cnrxVar2 = cnrxVar3;
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        r19 = cnsxVar;
                                                        r19.close();
                                                        throw th;
                                                    }
                                                } catch (SQLiteException e13) {
                                                    e = e13;
                                                    i3 = i3;
                                                    j7 = jA2;
                                                    ctzVar2 = ctzVar3;
                                                    cnrxVar2 = cnrxVar3;
                                                    j = jA3;
                                                    i = i2;
                                                    cqbd cqbdVarB222 = cnqz.a.b();
                                                    cqbdVarB222.I("Database exception");
                                                    cqbdVarB222.A(str3, uuidB);
                                                    cqbdVarB222.A(str, uuid4);
                                                    cqbdVarB222.s(e);
                                                    cnsxVar.close();
                                                    j8 = Long.MIN_VALUE;
                                                    long jA6222222 = cnqzVar2.d.a();
                                                    cqbd cqbdVarA2222222 = cnqz.a.a();
                                                    cqbdVarA2222222.I("Scan completes.");
                                                    cqbdVarA2222222.z("duration ms", jA6222222 - jA5);
                                                    cqbdVarA2222222.y("smsToAdd", arrayList3.size());
                                                    cqbdVarA2222222.y("mmsToAdd", ctzVar2.b());
                                                    cqbdVarA2222222.y("messagesToDelete", arrayList6.size());
                                                    cqbdVarA2222222.z("lastTimestampMillis", j8);
                                                    cqbdVarA2222222.A(str3, uuidB);
                                                    cqbdVarA2222222.A(str, uuid4);
                                                    cqbdVarA2222222.y("messagesToMerge", set.size());
                                                    cqbdVarA2222222.r();
                                                    cnsxVar.close();
                                                    j3 = j8;
                                                    uuid = uuidB;
                                                    ctzVar = ctzVar2;
                                                    arrayList2 = arrayList4;
                                                    cnrxVar = cnrxVar2;
                                                    j2 = j7;
                                                    str2 = str3;
                                                    uuid2 = uuid4;
                                                    arrayList = arrayList3;
                                                    jLongValue = j6;
                                                    cnqz.b(cnrxVar, arrayList, arrayList2, ctzVar, jLongValue, j3);
                                                    long j9222222 = j3;
                                                    ekgb ekgbVarN222222 = ekgb.n(arrayList5);
                                                    ArrayList arrayList7222222 = cnrxVar.b;
                                                    ArrayList arrayList8222222 = cnrxVar.a;
                                                    int size222222 = arrayList7222222.size() + arrayList8222222.size();
                                                    ArrayList arrayList9222222 = cnrxVar.c;
                                                    ArrayList arrayList10222222 = cnrxVar.d;
                                                    Set set3222222 = cnrxVar.g;
                                                    Set set4222222 = cnrxVar.e;
                                                    final UUID uuid5222222 = uuid2;
                                                    UUID uuid6222222 = uuid;
                                                    ((cnue) cnqzVar2.l.b()).a(uuid5222222, uuid6222222, size222222, arrayList9222222.size(), arrayList10222222.size(), set3222222.size(), set4222222.size(), ekgbVarN222222);
                                                    fcsuVar = cnqzVar2.j;
                                                    j4 = j;
                                                    if (!((cmqf) fcsuVar.b()).w(j4)) {
                                                    }
                                                } catch (Exception e14) {
                                                    e = e14;
                                                    i3 = i3;
                                                    j7 = jA2;
                                                    ctzVar2 = ctzVar3;
                                                    cnrxVar2 = cnrxVar3;
                                                    j = jA3;
                                                    i = i2;
                                                    cqaz.p("ForwardSyncBatchExecutor: unexpected failure in scan", e);
                                                    cnsxVar.close();
                                                    j8 = Long.MIN_VALUE;
                                                    long jA62222222 = cnqzVar2.d.a();
                                                    cqbd cqbdVarA22222222 = cnqz.a.a();
                                                    cqbdVarA22222222.I("Scan completes.");
                                                    cqbdVarA22222222.z("duration ms", jA62222222 - jA5);
                                                    cqbdVarA22222222.y("smsToAdd", arrayList3.size());
                                                    cqbdVarA22222222.y("mmsToAdd", ctzVar2.b());
                                                    cqbdVarA22222222.y("messagesToDelete", arrayList6.size());
                                                    cqbdVarA22222222.z("lastTimestampMillis", j8);
                                                    cqbdVarA22222222.A(str3, uuidB);
                                                    cqbdVarA22222222.A(str, uuid4);
                                                    cqbdVarA22222222.y("messagesToMerge", set.size());
                                                    cqbdVarA22222222.r();
                                                    cnsxVar.close();
                                                    j3 = j8;
                                                    uuid = uuidB;
                                                    ctzVar = ctzVar2;
                                                    arrayList2 = arrayList4;
                                                    cnrxVar = cnrxVar2;
                                                    j2 = j7;
                                                    str2 = str3;
                                                    uuid2 = uuid4;
                                                    arrayList = arrayList3;
                                                    jLongValue = j6;
                                                    cnqz.b(cnrxVar, arrayList, arrayList2, ctzVar, jLongValue, j3);
                                                    long j92222222 = j3;
                                                    ekgb ekgbVarN2222222 = ekgb.n(arrayList5);
                                                    ArrayList arrayList72222222 = cnrxVar.b;
                                                    ArrayList arrayList82222222 = cnrxVar.a;
                                                    int size2222222 = arrayList72222222.size() + arrayList82222222.size();
                                                    ArrayList arrayList92222222 = cnrxVar.c;
                                                    ArrayList arrayList102222222 = cnrxVar.d;
                                                    Set set32222222 = cnrxVar.g;
                                                    Set set42222222 = cnrxVar.e;
                                                    final UUID uuid52222222 = uuid2;
                                                    UUID uuid62222222 = uuid;
                                                    ((cnue) cnqzVar2.l.b()).a(uuid52222222, uuid62222222, size2222222, arrayList92222222.size(), arrayList102222222.size(), set32222222.size(), set42222222.size(), ekgbVarN2222222);
                                                    fcsuVar = cnqzVar2.j;
                                                    j4 = j;
                                                    if (!((cmqf) fcsuVar.b()).w(j4)) {
                                                    }
                                                }
                                            } catch (SQLiteException e15) {
                                                e = e15;
                                                i3 = i3;
                                                j7 = jA2;
                                                j = jA3;
                                                ctzVar2 = ctzVar3;
                                                str = "syncId";
                                                cnrxVar2 = cnrxVar3;
                                                uuid4 = uuidB2;
                                            } catch (Exception e16) {
                                                e = e16;
                                                i3 = i3;
                                                j7 = jA2;
                                                j = jA3;
                                                ctzVar2 = ctzVar3;
                                                str = "syncId";
                                                cnrxVar2 = cnrxVar3;
                                                uuid4 = uuidB2;
                                            }
                                        } catch (SQLiteException e17) {
                                            e = e17;
                                            i3 = i3;
                                            j = jA3;
                                            ctzVar2 = ctzVar3;
                                            str3 = "batchId";
                                            str = "syncId";
                                            cnrxVar2 = cnrxVar3;
                                            uuid4 = uuidB2;
                                            j7 = jA2;
                                            i = i2;
                                            cqbd cqbdVarB2222 = cnqz.a.b();
                                            cqbdVarB2222.I("Database exception");
                                            cqbdVarB2222.A(str3, uuidB);
                                            cqbdVarB2222.A(str, uuid4);
                                            cqbdVarB2222.s(e);
                                            cnsxVar.close();
                                            j8 = Long.MIN_VALUE;
                                            long jA622222222 = cnqzVar2.d.a();
                                            cqbd cqbdVarA222222222 = cnqz.a.a();
                                            cqbdVarA222222222.I("Scan completes.");
                                            cqbdVarA222222222.z("duration ms", jA622222222 - jA5);
                                            cqbdVarA222222222.y("smsToAdd", arrayList3.size());
                                            cqbdVarA222222222.y("mmsToAdd", ctzVar2.b());
                                            cqbdVarA222222222.y("messagesToDelete", arrayList6.size());
                                            cqbdVarA222222222.z("lastTimestampMillis", j8);
                                            cqbdVarA222222222.A(str3, uuidB);
                                            cqbdVarA222222222.A(str, uuid4);
                                            cqbdVarA222222222.y("messagesToMerge", set.size());
                                            cqbdVarA222222222.r();
                                            cnsxVar.close();
                                            j3 = j8;
                                            uuid = uuidB;
                                            ctzVar = ctzVar2;
                                            arrayList2 = arrayList4;
                                            cnrxVar = cnrxVar2;
                                            j2 = j7;
                                            str2 = str3;
                                            uuid2 = uuid4;
                                            arrayList = arrayList3;
                                            jLongValue = j6;
                                            cnqz.b(cnrxVar, arrayList, arrayList2, ctzVar, jLongValue, j3);
                                            long j922222222 = j3;
                                            ekgb ekgbVarN22222222 = ekgb.n(arrayList5);
                                            ArrayList arrayList722222222 = cnrxVar.b;
                                            ArrayList arrayList822222222 = cnrxVar.a;
                                            int size22222222 = arrayList722222222.size() + arrayList822222222.size();
                                            ArrayList arrayList922222222 = cnrxVar.c;
                                            ArrayList arrayList1022222222 = cnrxVar.d;
                                            Set set322222222 = cnrxVar.g;
                                            Set set422222222 = cnrxVar.e;
                                            final UUID uuid522222222 = uuid2;
                                            UUID uuid622222222 = uuid;
                                            ((cnue) cnqzVar2.l.b()).a(uuid522222222, uuid622222222, size22222222, arrayList922222222.size(), arrayList1022222222.size(), set322222222.size(), set422222222.size(), ekgbVarN22222222);
                                            fcsuVar = cnqzVar2.j;
                                            j4 = j;
                                            if (!((cmqf) fcsuVar.b()).w(j4)) {
                                            }
                                        } catch (Exception e18) {
                                            e = e18;
                                            i3 = i3;
                                            j = jA3;
                                            ctzVar2 = ctzVar3;
                                            str3 = "batchId";
                                            str = "syncId";
                                            cnrxVar2 = cnrxVar3;
                                            uuid4 = uuidB2;
                                            j7 = jA2;
                                            i = i2;
                                            cqaz.p("ForwardSyncBatchExecutor: unexpected failure in scan", e);
                                            cnsxVar.close();
                                            j8 = Long.MIN_VALUE;
                                            long jA6222222222 = cnqzVar2.d.a();
                                            cqbd cqbdVarA2222222222 = cnqz.a.a();
                                            cqbdVarA2222222222.I("Scan completes.");
                                            cqbdVarA2222222222.z("duration ms", jA6222222222 - jA5);
                                            cqbdVarA2222222222.y("smsToAdd", arrayList3.size());
                                            cqbdVarA2222222222.y("mmsToAdd", ctzVar2.b());
                                            cqbdVarA2222222222.y("messagesToDelete", arrayList6.size());
                                            cqbdVarA2222222222.z("lastTimestampMillis", j8);
                                            cqbdVarA2222222222.A(str3, uuidB);
                                            cqbdVarA2222222222.A(str, uuid4);
                                            cqbdVarA2222222222.y("messagesToMerge", set.size());
                                            cqbdVarA2222222222.r();
                                            cnsxVar.close();
                                            j3 = j8;
                                            uuid = uuidB;
                                            ctzVar = ctzVar2;
                                            arrayList2 = arrayList4;
                                            cnrxVar = cnrxVar2;
                                            j2 = j7;
                                            str2 = str3;
                                            uuid2 = uuid4;
                                            arrayList = arrayList3;
                                            jLongValue = j6;
                                            cnqz.b(cnrxVar, arrayList, arrayList2, ctzVar, jLongValue, j3);
                                            long j9222222222 = j3;
                                            ekgb ekgbVarN222222222 = ekgb.n(arrayList5);
                                            ArrayList arrayList7222222222 = cnrxVar.b;
                                            ArrayList arrayList8222222222 = cnrxVar.a;
                                            int size222222222 = arrayList7222222222.size() + arrayList8222222222.size();
                                            ArrayList arrayList9222222222 = cnrxVar.c;
                                            ArrayList arrayList10222222222 = cnrxVar.d;
                                            Set set3222222222 = cnrxVar.g;
                                            Set set4222222222 = cnrxVar.e;
                                            final UUID uuid5222222222 = uuid2;
                                            UUID uuid6222222222 = uuid;
                                            ((cnue) cnqzVar2.l.b()).a(uuid5222222222, uuid6222222222, size222222222, arrayList9222222222.size(), arrayList10222222222.size(), set3222222222.size(), set4222222222.size(), ekgbVarN222222222);
                                            fcsuVar = cnqzVar2.j;
                                            j4 = j;
                                            if (!((cmqf) fcsuVar.b()).w(j4)) {
                                            }
                                        }
                                    } catch (SQLiteException e19) {
                                        e = e19;
                                        cnsxVar = cnsxVarA;
                                    } catch (Exception e20) {
                                        e = e20;
                                        cnsxVar = cnsxVarA;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        r19 = cnsxVarA;
                                    }
                                    long jA62222222222 = cnqzVar2.d.a();
                                    cqbd cqbdVarA22222222222 = cnqz.a.a();
                                    cqbdVarA22222222222.I("Scan completes.");
                                    cqbdVarA22222222222.z("duration ms", jA62222222222 - jA5);
                                    cqbdVarA22222222222.y("smsToAdd", arrayList3.size());
                                    cqbdVarA22222222222.y("mmsToAdd", ctzVar2.b());
                                    cqbdVarA22222222222.y("messagesToDelete", arrayList6.size());
                                    cqbdVarA22222222222.z("lastTimestampMillis", j8);
                                    cqbdVarA22222222222.A(str3, uuidB);
                                    cqbdVarA22222222222.A(str, uuid4);
                                    cqbdVarA22222222222.y("messagesToMerge", set.size());
                                    cqbdVarA22222222222.r();
                                    cnsxVar.close();
                                    j3 = j8;
                                    uuid = uuidB;
                                    ctzVar = ctzVar2;
                                    arrayList2 = arrayList4;
                                    cnrxVar = cnrxVar2;
                                    j2 = j7;
                                    str2 = str3;
                                    uuid2 = uuid4;
                                    arrayList = arrayList3;
                                    jLongValue = j6;
                                } catch (Throwable th4) {
                                    th = th4;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                th = th;
                                try {
                                    r19.close();
                                    throw th;
                                } catch (Throwable th6) {
                                    th.addSuppressed(th6);
                                    throw th;
                                }
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            r19 = cnsxVarA;
                            th = th;
                            r19.close();
                            throw th;
                        }
                    } else {
                        j = jA3;
                        i = i2;
                        str = "syncId";
                        uuid = uuidB;
                        str2 = "batchId";
                        arrayList = arrayList3;
                        arrayList2 = arrayList4;
                        ctzVar = ctzVar3;
                        uuid2 = uuidB2;
                        cnrxVar = cnrxVar3;
                        j2 = jA2;
                        j3 = Long.MIN_VALUE;
                    }
                    cnqz.b(cnrxVar, arrayList, arrayList2, ctzVar, jLongValue, j3);
                    long j92222222222 = j3;
                    ekgb ekgbVarN2222222222 = ekgb.n(arrayList5);
                    ArrayList arrayList72222222222 = cnrxVar.b;
                    ArrayList arrayList82222222222 = cnrxVar.a;
                    int size2222222222 = arrayList72222222222.size() + arrayList82222222222.size();
                    ArrayList arrayList92222222222 = cnrxVar.c;
                    ArrayList arrayList102222222222 = cnrxVar.d;
                    Set set32222222222 = cnrxVar.g;
                    Set set42222222222 = cnrxVar.e;
                    final UUID uuid52222222222 = uuid2;
                    UUID uuid62222222222 = uuid;
                    ((cnue) cnqzVar2.l.b()).a(uuid52222222222, uuid62222222222, size2222222222, arrayList92222222222.size(), arrayList102222222222.size(), set32222222222.size(), set42222222222.size(), ekgbVarN2222222222);
                    fcsuVar = cnqzVar2.j;
                    j4 = j;
                    if (!((cmqf) fcsuVar.b()).w(j4)) {
                        cqbd cqbdVarE = cnqz.a.e();
                        cqbdVarE.I("Ignoring orphan sync batch for messages from");
                        cqbdVarE.H(j2);
                        cqbdVarE.I("to");
                        cqbdVarE.H(j4);
                        cqbdVarE.A(str2, uuid62222222222);
                        cqbdVarE.A(str, uuid52222222222);
                        cqbdVarE.r();
                        cnuc cnucVar = (cnuc) cnqzVar2.m.b();
                        Duration durationA = cnqzVar2.a(instantF);
                        enpp enppVar = (enpp) enpr.a.createBuilder();
                        evqs evqsVarA = cnru.a(uuid62222222222);
                        enppVar.copyOnWrite();
                        enpr enprVar = (enpr) enppVar.instance;
                        enprVar.b |= 1;
                        enprVar.c = evqsVarA;
                        evrj evrjVarA = evwz.a(durationA);
                        enppVar.copyOnWrite();
                        enpr enprVar2 = (enpr) enppVar.instance;
                        evrjVarA.getClass();
                        enprVar2.e = evrjVarA;
                        enprVar2.b |= 4;
                        cnucVar.a.b(uuid52222222222, ekgb.r(enqm.BATCH_IS_ORPHAN), (enpr) enppVar.build());
                        return cbcw.k();
                    }
                    cnrx cnrxVar4 = cnrxVar;
                    boolean zT = ((cmqf) fcsuVar.b()).t(j92222222222);
                    if (j92222222222 == Long.MIN_VALUE) {
                        cqbd cqbdVarB3 = cnqz.a.b();
                        cqbdVarB3.I("Sync failed - terminating");
                        cqbdVarB3.A(str2, uuid62222222222);
                        cqbdVarB3.A(str, uuid52222222222);
                        cqbdVarB3.r();
                        crqv crqvVar = cnqzVar2.c;
                        crqvVar.k("last_sync_time_millis", jA4);
                        crqvVar.k("last_full_sync_time_millis", jA4);
                        cnuc cnucVar2 = (cnuc) cnqzVar2.m.b();
                        Duration durationA2 = cnqzVar2.a(instantF);
                        enpp enppVar2 = (enpp) enpr.a.createBuilder();
                        evqs evqsVarA2 = cnru.a(uuid62222222222);
                        enppVar2.copyOnWrite();
                        enpr enprVar3 = (enpr) enppVar2.instance;
                        enprVar3.b |= 1;
                        enprVar3.c = evqsVarA2;
                        evrj evrjVarA2 = evwz.a(durationA2);
                        enppVar2.copyOnWrite();
                        enpr enprVar4 = (enpr) enppVar2.instance;
                        evrjVarA2.getClass();
                        enprVar4.e = evrjVarA2;
                        enprVar4.b |= 4;
                        cnucVar2.a.b(uuid52222222222, ekgb.r(enqm.CURSOR_SCAN_FAILED), (enpr) enppVar2.build());
                        ((cmqf) fcsuVar.b()).g();
                        return cbcw.k();
                    }
                    if (zT) {
                        cqbd cqbdVarE2 = cnqz.a.e();
                        cqbdVarE2.I("Redoing dirty sync batch of messages from");
                        cqbdVarE2.H(j2);
                        cqbdVarE2.I("to");
                        cqbdVarE2.H(j4);
                        cqbdVarE2.A(str2, uuid62222222222);
                        cqbdVarE2.A(str, uuid52222222222);
                        cqbdVarE2.r();
                        fcsu fcsuVar2 = cnqzVar2.j;
                        final UUID uuidRandomUUID = UUID.randomUUID();
                        ((cmqf) fcsuVar2.b()).r(j4);
                        cnuc cnucVar3 = (cnuc) cnqzVar2.m.b();
                        Duration durationA3 = cnqzVar2.a(instantF);
                        enpp enppVar3 = (enpp) enpr.a.createBuilder();
                        evqs evqsVarA3 = cnru.a(uuid62222222222);
                        enppVar3.copyOnWrite();
                        enpr enprVar5 = (enpr) enppVar3.instance;
                        enprVar5.b |= 1;
                        enprVar5.c = evqsVarA3;
                        evqs evqsVarA4 = cnru.a(uuidRandomUUID);
                        enppVar3.copyOnWrite();
                        enpr enprVar6 = (enpr) enppVar3.instance;
                        enprVar6.b |= 8;
                        enprVar6.f = evqsVarA4;
                        enppVar3.copyOnWrite();
                        enpr enprVar7 = (enpr) enppVar3.instance;
                        enprVar7.g = 2;
                        enprVar7.b |= 16;
                        evrj evrjVarA3 = evwz.a(durationA3);
                        enppVar3.copyOnWrite();
                        enpr enprVar8 = (enpr) enppVar3.instance;
                        evrjVarA3.getClass();
                        enprVar8.e = evrjVarA3;
                        enprVar8.b |= 4;
                        cnucVar3.a.b(uuid52222222222, ekgb.r(enqm.BATCH_IS_DIRTY), (enpr) enppVar3.build());
                        final long j10 = j2;
                        ((Optional) cnqzVar2.k.b()).ifPresent(new Consumer() { // from class: cnqy
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Consumer
                            /* renamed from: accept */
                            public final void z(Object obj2) {
                                long j11 = jA4;
                                ((cnrb) obj2).a(Instant.ofEpochMilli(j10), Instant.ofEpochMilli(j4), Instant.ofEpochMilli(j11), i3, i, enqqVarB, uuid52222222222, uuidRandomUUID);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                return Consumer$CC.$default$andThen(this, consumer);
                            }
                        });
                        return cbcw.i();
                    }
                    final int i4 = i;
                    int iA2 = cnrxVar4.a();
                    if (iA2 > 0) {
                        cogw cogwVar2 = cnqzVar2.d;
                        fcsu fcsuVar3 = cnqzVar2.g;
                        long jA7 = cogwVar2.a();
                        cntz cntzVar = (cntz) fcsuVar3.b();
                        uuid3 = uuid52222222222;
                        cntzVar.a(arrayList82222222222, arrayList72222222222, arrayList92222222222, arrayList102222222222, set42222222222, set32222222222).e();
                        j5 = j2;
                        jA = cogwVar2.a() - jA7;
                        cqbd cqbdVarC2 = cnqz.a.c();
                        cqbdVarC2.I("Updated local database.");
                        cqbdVarC2.y("added SMS", arrayList82222222222.size());
                        cqbdVarC2.y("added MMS", arrayList72222222222.size());
                        cqbdVarC2.y("added RCS", arrayList92222222222.size());
                        cqbdVarC2.y("deleted Messages", arrayList102222222222.size());
                        cqbdVarC2.y("moved threads", set32222222222.size());
                        cqbdVarC2.z("transactionTimeMillis", jA);
                        cqbdVarC2.A(str2, uuid62222222222);
                        cqbdVarC2.A(str, uuid3);
                        cqbdVarC2.r();
                        cnqzVar2.p.h("ForwardSyncBatchExecutor");
                    } else {
                        j5 = j2;
                        uuid3 = uuid52222222222;
                        cqbd cqbdVarA4 = cnqz.a.a();
                        cqbdVarA4.I("No local database updates to make.");
                        cqbdVarA4.A(str2, uuid62222222222);
                        cqbdVarA4.A(str, uuid3);
                        cqbdVarA4.r();
                        if (!((cmqf) fcsuVar.b()).s()) {
                            cnqzVar2.p.c();
                        }
                        jA = 0;
                    }
                    if (j92222222222 < 0 || j92222222222 < j5) {
                        long j11 = j5;
                        crqv crqvVar2 = cnqzVar2.c;
                        crqvVar2.k("last_sync_time_millis", jA4);
                        if (j11 < 0) {
                            crqvVar2.k("last_full_sync_time_millis", jA4);
                        }
                        final long epochMilli = cnqzVar2.d.f().toEpochMilli();
                        fcsu fcsuVar4 = cnqzVar2.h;
                        cnsx cnsxVarA2 = ((cnsy) fcsuVar4.b()).a(jA4, epochMilli);
                        try {
                            cnsx cnsxVarA3 = ((cnsy) fcsuVar4.b()).a(-1L, jA4);
                            try {
                                if (!cnsxVarA2.j()) {
                                    cqbd cqbdVarC3 = cnqz.a.c();
                                    cqbdVarC3.I("Changed messages after sync; scheduling an incremental sync now.");
                                    cqbdVarC3.A(str2, uuid62222222222);
                                    cqbdVarC3.A(str, uuid3);
                                    cqbdVarC3.r();
                                    final UUID uuidRandomUUID2 = UUID.randomUUID();
                                    ((cmqf) fcsuVar.b()).r(epochMilli);
                                    final UUID uuid7 = uuid3;
                                    ((cnuc) cnqzVar2.m.b()).a(uuid7, uuid62222222222, uuidRandomUUID2, 4, Duration.ofMillis(jA), cnqzVar2.a(instantF), ekoe.a);
                                    ((Optional) cnqzVar2.k.b()).ifPresent(new Consumer() { // from class: cnqv
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Consumer
                                        /* renamed from: accept */
                                        public final void z(Object obj2) {
                                            int i5 = i4;
                                            enqq enqqVar = enqqVarB;
                                            UUID uuid8 = uuid7;
                                            UUID uuid9 = uuidRandomUUID2;
                                            long j12 = epochMilli;
                                            long j13 = jA4;
                                            ((cnrb) obj2).a(Instant.ofEpochMilli(j13), Instant.ofEpochMilli(j12), Instant.ofEpochMilli(j13), 0, i5, enqqVar, uuid8, uuid9);
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                            return Consumer$CC.$default$andThen(this, consumer);
                                        }
                                    });
                                } else if (cnsxVarA3.j()) {
                                    cqbd cqbdVarC4 = cnqz.a.c();
                                    cqbdVarC4.I("All messages now in sync");
                                    cqbdVarC4.A(str2, uuid62222222222);
                                    cqbdVarC4.A(str, uuid3);
                                    cqbdVarC4.r();
                                    cnuc cnucVar4 = (cnuc) cnqzVar2.m.b();
                                    Duration durationOfMillis = Duration.ofMillis(jA);
                                    Duration durationA4 = cnqzVar2.a(instantF);
                                    enpp enppVar4 = (enpp) enpr.a.createBuilder();
                                    evqs evqsVarA5 = cnru.a(uuid62222222222);
                                    enppVar4.copyOnWrite();
                                    enpr enprVar9 = (enpr) enppVar4.instance;
                                    enprVar9.b |= 1;
                                    enprVar9.c = evqsVarA5;
                                    evrj evrjVarA4 = evwz.a(durationA4);
                                    enppVar4.copyOnWrite();
                                    enpr enprVar10 = (enpr) enppVar4.instance;
                                    evrjVarA4.getClass();
                                    enprVar10.e = evrjVarA4;
                                    enprVar10.b |= 4;
                                    evrj evrjVarA5 = evwz.a(durationOfMillis);
                                    enppVar4.copyOnWrite();
                                    enpr enprVar11 = (enpr) enppVar4.instance;
                                    evrjVarA5.getClass();
                                    enprVar11.d = evrjVarA5;
                                    enprVar11.b |= 2;
                                    cnucVar4.a.b(uuid3, ekoe.a, (enpr) enppVar4.build());
                                    ((cmqf) fcsuVar.b()).g();
                                    ((ajfo) cnqzVar2.e.b()).b(new dzfh("Telephony DB synced"));
                                } else {
                                    cqbd cqbdVarE3 = cnqz.a.e();
                                    cqbdVarE3.I("Changed messages before sync batch; scheduling a full sync now.");
                                    cqbdVarE3.A(str2, uuid62222222222);
                                    cqbdVarE3.A(str, uuid3);
                                    cqbdVarE3.r();
                                    final UUID uuidRandomUUID3 = UUID.randomUUID();
                                    ((cmqf) fcsuVar.b()).r(jA4);
                                    final UUID uuid8 = uuid3;
                                    ((cnuc) cnqzVar2.m.b()).a(uuid8, uuid62222222222, uuidRandomUUID3, 5, Duration.ofMillis(jA), cnqzVar2.a(instantF), ekoe.a);
                                    ((Optional) cnqzVar2.k.b()).ifPresent(new Consumer() { // from class: cnqw
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Consumer
                                        /* renamed from: accept */
                                        public final void z(Object obj2) {
                                            int i5 = i4;
                                            enqq enqqVar = enqqVarB;
                                            UUID uuid9 = uuid8;
                                            UUID uuid10 = uuidRandomUUID3;
                                            long j12 = jA4;
                                            ((cnrb) obj2).a(Instant.ofEpochMilli(-1L), Instant.ofEpochMilli(j12), Instant.ofEpochMilli(j12), 0, i5, enqqVar, uuid9, uuid10);
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                            return Consumer$CC.$default$andThen(this, consumer);
                                        }
                                    });
                                }
                                cnsxVarA3.close();
                                cnsxVarA2.close();
                            } finally {
                            }
                        } finally {
                        }
                    } else {
                        cqbd cqbdVarA5 = cnqz.a.a();
                        cqbdVarA5.I("More messages to sync; scheduling next sync batch now.");
                        cqbdVarA5.A(str2, uuid62222222222);
                        cqbdVarA5.A(str, uuid3);
                        cqbdVarA5.r();
                        int iLongValue = jA > 0 ? (int) ((iA2 / jA) * ((Long) cnrt.c.e()).longValue()) : 0;
                        final long j12 = j92222222222 + 1;
                        final UUID uuidRandomUUID4 = UUID.randomUUID();
                        ((cmqf) fcsuVar.b()).r(j12);
                        final UUID uuid9 = uuid3;
                        ((cnuc) cnqzVar2.m.b()).a(uuid9, uuid62222222222, uuidRandomUUID4, 2, Duration.ofMillis(jA), cnqzVar2.a(instantF), ekoe.a);
                        final long j13 = j5;
                        final int i5 = iLongValue;
                        ((Optional) cnqzVar2.k.b()).ifPresent(new Consumer() { // from class: cnqu
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Consumer
                            /* renamed from: accept */
                            public final void z(Object obj2) {
                                long j14 = jA4;
                                ((cnrb) obj2).a(Instant.ofEpochMilli(j13), Instant.ofEpochMilli(j12), Instant.ofEpochMilli(j14), i5, i4, enqqVarB, uuid9, uuidRandomUUID4);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                return Consumer$CC.$default$andThen(this, consumer);
                            }
                        });
                    }
                    return cbcw.i();
                }
            }, cnqzVar.b);
        }
        cnqz.a.p("Legacy Forward Sync cannot start: missing permissions.");
        return eijx.e(cbcw.k());
    }
}
