package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import com.android.vcard.VCardConfig;
import j$.time.Duration;
import j$.time.Instant;
import j$.util.Map;
import j$.util.concurrent.ThreadLocalRandom;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bxbe implements bxam {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/datamodel/layer/LoggingPlugin");
    public static final ekrg b = ekrg.c("com/google/android/apps/messaging/shared/datamodel/layer/LoggingPlugin");
    public final eygg c;
    public final eygg d;
    public final AtomicInteger e = new AtomicInteger(0);
    private final eygg f;
    private final aptk g;
    private final fcsu h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bxbe(eygg eyggVar, eygg eyggVar2, aptk aptkVar, eygg eyggVar3, fcsu fcsuVar) {
        this.c = eyggVar;
        this.f = eyggVar2;
        this.g = aptkVar;
        this.d = eyggVar3;
        this.h = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bxam
    public final /* synthetic */ int e(Exception exc, int i, dqtx dqtxVar) {
        return 1;
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    final Map f() throws IOException {
        HashMap map = new HashMap();
        Instant instantF = ((cogw) this.f.b()).f();
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(new File("/proc/thread-self/io")));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    List listI = ejxk.b(' ').i(line);
                    map.put(((String) listI.get(0)).substring(0, ((String) listI.get(0)).length() - 1), Integer.valueOf((String) listI.get(1)));
                } finally {
                }
            }
            bufferedReader.close();
        } catch (IOException e) {
            ((ekrd) ((ekrd) ((ekrd) b.j()).g(e)).h("com/google/android/apps/messaging/shared/datamodel/layer/LoggingPlugin", "readIoCounts", (char) 176, "LoggingPlugin.java")).q("got io exception reading /proc/thread-self/io");
        }
        map.put("cost_millis", Integer.valueOf((int) Duration.between(instantF, ((cogw) this.f.b()).f()).toMillis()));
        return map;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0151  */
    @Override // defpackage.bxam
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Closeable m(final dqtx dqtxVar) {
        final dqrz dqrzVar;
        boolean zJ = cqbe.j();
        dqsb dqsbVar = ((dqov) dqtxVar).a;
        if (zJ && dqsbVar.c()) {
            throw new IllegalStateException("required logging tag is missing");
        }
        if (dqsbVar.c()) {
            dqsbVar = new dqsb("unknown_query");
        }
        String string = dqsbVar.toString();
        if (dqsb.b.toString().equals(string) || dqsb.c.toString().equals(string)) {
            return null;
        }
        final elxi elxiVar = (elxi) elxk.a.createBuilder();
        elxiVar.copyOnWrite();
        elxk elxkVar = (elxk) elxiVar.instance;
        elxkVar.b |= 2;
        elxkVar.d = string;
        String strD = eiiy.d();
        elxiVar.copyOnWrite();
        elxk elxkVar2 = (elxk) elxiVar.instance;
        strD.getClass();
        elxkVar2.b |= 256;
        elxkVar2.k = strD;
        switch (r1.b) {
            case QUERY:
                elxiVar.copyOnWrite();
                elxk elxkVar3 = (elxk) elxiVar.instance;
                elxkVar3.c = 1;
                elxkVar3.b = 1 | elxkVar3.b;
                int andIncrement = this.e.getAndIncrement();
                elxiVar.copyOnWrite();
                elxk elxkVar4 = (elxk) elxiVar.instance;
                elxkVar4.b |= 32;
                elxkVar4.h = andIncrement;
                final Map mapF = ((apsg) this.d.b()).a() ? f() : null;
                final cogw cogwVar = (cogw) this.f.b();
                final long millis = cogwVar.d().toMillis();
                final long jA = cogwVar.a();
                dqrzVar = new dqrz() { // from class: bxbc
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.dqrz
                    public final void a() {
                        Map map;
                        dqtx dqtxVar2 = dqtxVar;
                        dqov dqovVar = (dqov) dqtxVar2;
                        dqus dqusVar = dqovVar.b;
                        bxbe bxbeVar = this.a;
                        if (dqusVar == dqus.QUERY) {
                            bxbeVar.e.getAndDecrement();
                        }
                        long j = millis;
                        long j2 = jA;
                        cogw cogwVar2 = cogwVar;
                        elxi elxiVar2 = elxiVar;
                        aill aillVar = (aill) bxbeVar.c.b();
                        int iIntValue = dqovVar.e.intValue();
                        elxiVar2.copyOnWrite();
                        elxk elxkVar5 = (elxk) elxiVar2.instance;
                        elxk elxkVar6 = elxk.a;
                        elxkVar5.b |= 4;
                        elxkVar5.e = iIntValue;
                        long jA2 = cogwVar2.a() - j2;
                        elxiVar2.copyOnWrite();
                        elxk elxkVar7 = (elxk) elxiVar2.instance;
                        elxkVar7.b |= 8;
                        elxkVar7.f = jA2;
                        long millis2 = cogwVar2.d().toMillis() - j;
                        elxiVar2.copyOnWrite();
                        elxk elxkVar8 = (elxk) elxiVar2.instance;
                        elxkVar8.b |= 16;
                        elxkVar8.g = millis2;
                        eygg eyggVar = bxbeVar.d;
                        Map mapF2 = ((apsg) eyggVar.b()).a() ? bxbeVar.f() : null;
                        if (((apsg) eyggVar.b()).a() && (map = mapF) != null && mapF2 != null) {
                            try {
                                int iIntValue2 = ((Integer) Map.EL.getOrDefault(mapF2, "rchar", 0)).intValue() - ((Integer) Map.EL.getOrDefault(map, "rchar", 0)).intValue();
                                int iIntValue3 = ((Integer) Map.EL.getOrDefault(mapF2, "wchar", 0)).intValue() - ((Integer) Map.EL.getOrDefault(map, "wchar", 0)).intValue();
                                elxiVar2.copyOnWrite();
                                elxk elxkVar9 = (elxk) elxiVar2.instance;
                                elxkVar9.b |= 64;
                                elxkVar9.i = iIntValue2;
                                elxiVar2.copyOnWrite();
                                elxk elxkVar10 = (elxk) elxiVar2.instance;
                                elxkVar10.b |= 128;
                                elxkVar10.j = iIntValue3;
                                if (iIntValue2 > 0 || iIntValue3 > 0) {
                                    ((ekrd) ((ekrd) bxbe.b.g()).h("com/google/android/apps/messaging/shared/datamodel/layer/LoggingPlugin", "addIoCounters", 315, "LoggingPlugin.java")).K("%s %s r:%d, w:%d (cost %d)", dqusVar, ((dqov) dqtxVar2).a, Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue3), Integer.valueOf(((Integer) Map.EL.getOrDefault(map, "cost_millis", -1)).intValue() + ((Integer) Map.EL.getOrDefault(mapF2, "cost_millis", -1)).intValue()));
                                }
                            } catch (Throwable th) {
                                ((ekrd) ((ekrd) ((ekrd) bxbe.b.j()).g(th)).h("com/google/android/apps/messaging/shared/datamodel/layer/LoggingPlugin", "addIoCounters", (char) 324, "LoggingPlugin.java")).q("error trying to log i/o counts");
                            }
                        }
                        ellg ellgVar = (ellg) ellh.a.createBuilder();
                        ellf ellfVar = ellf.DATABASE_OPERATION;
                        ellgVar.copyOnWrite();
                        ellh ellhVar = (ellh) ellgVar.instance;
                        ellhVar.j = ellfVar.f11do;
                        ellhVar.b |= 1;
                        elxk elxkVar11 = (elxk) elxiVar2.build();
                        ellgVar.copyOnWrite();
                        ellh ellhVar2 = (ellh) ellgVar.instance;
                        elxkVar11.getClass();
                        ellhVar2.bo = elxkVar11;
                        ellhVar2.f |= VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES;
                        aillVar.j(ellgVar);
                    }
                };
                break;
            case READ:
            case WRITE:
            case BEGIN_NESTED_TRANSACTION:
            case END_NESTED_TRANSACTION:
            case BEGIN_SCOPE:
            case END_SCOPE:
            case CLOSE:
                dqrzVar = new dqrz() { // from class: bxaz
                    @Override // defpackage.dqrz
                    public final void a() {
                    }
                };
                break;
            case INSERT:
                elxiVar.copyOnWrite();
                elxk elxkVar5 = (elxk) elxiVar.instance;
                elxkVar5.c = 2;
                elxkVar5.b = 1 | elxkVar5.b;
                final java.util.Map mapF2 = ((apsg) this.d.b()).a() ? f() : null;
                final cogw cogwVar2 = (cogw) this.f.b();
                final long millis2 = cogwVar2.d().toMillis();
                final long jA2 = cogwVar2.a();
                dqrzVar = new dqrz() { // from class: bxbc
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.dqrz
                    public final void a() {
                        java.util.Map map;
                        dqtx dqtxVar2 = dqtxVar;
                        dqov dqovVar = (dqov) dqtxVar2;
                        dqus dqusVar = dqovVar.b;
                        bxbe bxbeVar = this.a;
                        if (dqusVar == dqus.QUERY) {
                            bxbeVar.e.getAndDecrement();
                        }
                        long j = millis2;
                        long j2 = jA2;
                        cogw cogwVar22 = cogwVar2;
                        elxi elxiVar2 = elxiVar;
                        aill aillVar = (aill) bxbeVar.c.b();
                        int iIntValue = dqovVar.e.intValue();
                        elxiVar2.copyOnWrite();
                        elxk elxkVar52 = (elxk) elxiVar2.instance;
                        elxk elxkVar6 = elxk.a;
                        elxkVar52.b |= 4;
                        elxkVar52.e = iIntValue;
                        long jA22 = cogwVar22.a() - j2;
                        elxiVar2.copyOnWrite();
                        elxk elxkVar7 = (elxk) elxiVar2.instance;
                        elxkVar7.b |= 8;
                        elxkVar7.f = jA22;
                        long millis22 = cogwVar22.d().toMillis() - j;
                        elxiVar2.copyOnWrite();
                        elxk elxkVar8 = (elxk) elxiVar2.instance;
                        elxkVar8.b |= 16;
                        elxkVar8.g = millis22;
                        eygg eyggVar = bxbeVar.d;
                        java.util.Map mapF22 = ((apsg) eyggVar.b()).a() ? bxbeVar.f() : null;
                        if (((apsg) eyggVar.b()).a() && (map = mapF2) != null && mapF22 != null) {
                            try {
                                int iIntValue2 = ((Integer) Map.EL.getOrDefault(mapF22, "rchar", 0)).intValue() - ((Integer) Map.EL.getOrDefault(map, "rchar", 0)).intValue();
                                int iIntValue3 = ((Integer) Map.EL.getOrDefault(mapF22, "wchar", 0)).intValue() - ((Integer) Map.EL.getOrDefault(map, "wchar", 0)).intValue();
                                elxiVar2.copyOnWrite();
                                elxk elxkVar9 = (elxk) elxiVar2.instance;
                                elxkVar9.b |= 64;
                                elxkVar9.i = iIntValue2;
                                elxiVar2.copyOnWrite();
                                elxk elxkVar10 = (elxk) elxiVar2.instance;
                                elxkVar10.b |= 128;
                                elxkVar10.j = iIntValue3;
                                if (iIntValue2 > 0 || iIntValue3 > 0) {
                                    ((ekrd) ((ekrd) bxbe.b.g()).h("com/google/android/apps/messaging/shared/datamodel/layer/LoggingPlugin", "addIoCounters", 315, "LoggingPlugin.java")).K("%s %s r:%d, w:%d (cost %d)", dqusVar, ((dqov) dqtxVar2).a, Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue3), Integer.valueOf(((Integer) Map.EL.getOrDefault(map, "cost_millis", -1)).intValue() + ((Integer) Map.EL.getOrDefault(mapF22, "cost_millis", -1)).intValue()));
                                }
                            } catch (Throwable th) {
                                ((ekrd) ((ekrd) ((ekrd) bxbe.b.j()).g(th)).h("com/google/android/apps/messaging/shared/datamodel/layer/LoggingPlugin", "addIoCounters", (char) 324, "LoggingPlugin.java")).q("error trying to log i/o counts");
                            }
                        }
                        ellg ellgVar = (ellg) ellh.a.createBuilder();
                        ellf ellfVar = ellf.DATABASE_OPERATION;
                        ellgVar.copyOnWrite();
                        ellh ellhVar = (ellh) ellgVar.instance;
                        ellhVar.j = ellfVar.f11do;
                        ellhVar.b |= 1;
                        elxk elxkVar11 = (elxk) elxiVar2.build();
                        ellgVar.copyOnWrite();
                        ellh ellhVar2 = (ellh) ellgVar.instance;
                        elxkVar11.getClass();
                        ellhVar2.bo = elxkVar11;
                        ellhVar2.f |= VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES;
                        aillVar.j(ellgVar);
                    }
                };
                break;
            case DELETE:
                elxiVar.copyOnWrite();
                elxk elxkVar6 = (elxk) elxiVar.instance;
                elxkVar6.c = 4;
                elxkVar6.b = 1 | elxkVar6.b;
                final java.util.Map mapF22 = ((apsg) this.d.b()).a() ? f() : null;
                final cogw cogwVar22 = (cogw) this.f.b();
                final long millis22 = cogwVar22.d().toMillis();
                final long jA22 = cogwVar22.a();
                dqrzVar = new dqrz() { // from class: bxbc
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.dqrz
                    public final void a() {
                        java.util.Map map;
                        dqtx dqtxVar2 = dqtxVar;
                        dqov dqovVar = (dqov) dqtxVar2;
                        dqus dqusVar = dqovVar.b;
                        bxbe bxbeVar = this.a;
                        if (dqusVar == dqus.QUERY) {
                            bxbeVar.e.getAndDecrement();
                        }
                        long j = millis22;
                        long j2 = jA22;
                        cogw cogwVar222 = cogwVar22;
                        elxi elxiVar2 = elxiVar;
                        aill aillVar = (aill) bxbeVar.c.b();
                        int iIntValue = dqovVar.e.intValue();
                        elxiVar2.copyOnWrite();
                        elxk elxkVar52 = (elxk) elxiVar2.instance;
                        elxk elxkVar62 = elxk.a;
                        elxkVar52.b |= 4;
                        elxkVar52.e = iIntValue;
                        long jA222 = cogwVar222.a() - j2;
                        elxiVar2.copyOnWrite();
                        elxk elxkVar7 = (elxk) elxiVar2.instance;
                        elxkVar7.b |= 8;
                        elxkVar7.f = jA222;
                        long millis222 = cogwVar222.d().toMillis() - j;
                        elxiVar2.copyOnWrite();
                        elxk elxkVar8 = (elxk) elxiVar2.instance;
                        elxkVar8.b |= 16;
                        elxkVar8.g = millis222;
                        eygg eyggVar = bxbeVar.d;
                        java.util.Map mapF222 = ((apsg) eyggVar.b()).a() ? bxbeVar.f() : null;
                        if (((apsg) eyggVar.b()).a() && (map = mapF22) != null && mapF222 != null) {
                            try {
                                int iIntValue2 = ((Integer) Map.EL.getOrDefault(mapF222, "rchar", 0)).intValue() - ((Integer) Map.EL.getOrDefault(map, "rchar", 0)).intValue();
                                int iIntValue3 = ((Integer) Map.EL.getOrDefault(mapF222, "wchar", 0)).intValue() - ((Integer) Map.EL.getOrDefault(map, "wchar", 0)).intValue();
                                elxiVar2.copyOnWrite();
                                elxk elxkVar9 = (elxk) elxiVar2.instance;
                                elxkVar9.b |= 64;
                                elxkVar9.i = iIntValue2;
                                elxiVar2.copyOnWrite();
                                elxk elxkVar10 = (elxk) elxiVar2.instance;
                                elxkVar10.b |= 128;
                                elxkVar10.j = iIntValue3;
                                if (iIntValue2 > 0 || iIntValue3 > 0) {
                                    ((ekrd) ((ekrd) bxbe.b.g()).h("com/google/android/apps/messaging/shared/datamodel/layer/LoggingPlugin", "addIoCounters", 315, "LoggingPlugin.java")).K("%s %s r:%d, w:%d (cost %d)", dqusVar, ((dqov) dqtxVar2).a, Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue3), Integer.valueOf(((Integer) Map.EL.getOrDefault(map, "cost_millis", -1)).intValue() + ((Integer) Map.EL.getOrDefault(mapF222, "cost_millis", -1)).intValue()));
                                }
                            } catch (Throwable th) {
                                ((ekrd) ((ekrd) ((ekrd) bxbe.b.j()).g(th)).h("com/google/android/apps/messaging/shared/datamodel/layer/LoggingPlugin", "addIoCounters", (char) 324, "LoggingPlugin.java")).q("error trying to log i/o counts");
                            }
                        }
                        ellg ellgVar = (ellg) ellh.a.createBuilder();
                        ellf ellfVar = ellf.DATABASE_OPERATION;
                        ellgVar.copyOnWrite();
                        ellh ellhVar = (ellh) ellgVar.instance;
                        ellhVar.j = ellfVar.f11do;
                        ellhVar.b |= 1;
                        elxk elxkVar11 = (elxk) elxiVar2.build();
                        ellgVar.copyOnWrite();
                        ellh ellhVar2 = (ellh) ellgVar.instance;
                        elxkVar11.getClass();
                        ellhVar2.bo = elxkVar11;
                        ellhVar2.f |= VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES;
                        aillVar.j(ellgVar);
                    }
                };
                break;
            case UPDATE:
                elxiVar.copyOnWrite();
                elxk elxkVar7 = (elxk) elxiVar.instance;
                elxkVar7.c = 3;
                elxkVar7.b = 1 | elxkVar7.b;
                final java.util.Map mapF222 = ((apsg) this.d.b()).a() ? f() : null;
                final cogw cogwVar222 = (cogw) this.f.b();
                final long millis222 = cogwVar222.d().toMillis();
                final long jA222 = cogwVar222.a();
                dqrzVar = new dqrz() { // from class: bxbc
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.dqrz
                    public final void a() {
                        java.util.Map map;
                        dqtx dqtxVar2 = dqtxVar;
                        dqov dqovVar = (dqov) dqtxVar2;
                        dqus dqusVar = dqovVar.b;
                        bxbe bxbeVar = this.a;
                        if (dqusVar == dqus.QUERY) {
                            bxbeVar.e.getAndDecrement();
                        }
                        long j = millis222;
                        long j2 = jA222;
                        cogw cogwVar2222 = cogwVar222;
                        elxi elxiVar2 = elxiVar;
                        aill aillVar = (aill) bxbeVar.c.b();
                        int iIntValue = dqovVar.e.intValue();
                        elxiVar2.copyOnWrite();
                        elxk elxkVar52 = (elxk) elxiVar2.instance;
                        elxk elxkVar62 = elxk.a;
                        elxkVar52.b |= 4;
                        elxkVar52.e = iIntValue;
                        long jA2222 = cogwVar2222.a() - j2;
                        elxiVar2.copyOnWrite();
                        elxk elxkVar72 = (elxk) elxiVar2.instance;
                        elxkVar72.b |= 8;
                        elxkVar72.f = jA2222;
                        long millis2222 = cogwVar2222.d().toMillis() - j;
                        elxiVar2.copyOnWrite();
                        elxk elxkVar8 = (elxk) elxiVar2.instance;
                        elxkVar8.b |= 16;
                        elxkVar8.g = millis2222;
                        eygg eyggVar = bxbeVar.d;
                        java.util.Map mapF2222 = ((apsg) eyggVar.b()).a() ? bxbeVar.f() : null;
                        if (((apsg) eyggVar.b()).a() && (map = mapF222) != null && mapF2222 != null) {
                            try {
                                int iIntValue2 = ((Integer) Map.EL.getOrDefault(mapF2222, "rchar", 0)).intValue() - ((Integer) Map.EL.getOrDefault(map, "rchar", 0)).intValue();
                                int iIntValue3 = ((Integer) Map.EL.getOrDefault(mapF2222, "wchar", 0)).intValue() - ((Integer) Map.EL.getOrDefault(map, "wchar", 0)).intValue();
                                elxiVar2.copyOnWrite();
                                elxk elxkVar9 = (elxk) elxiVar2.instance;
                                elxkVar9.b |= 64;
                                elxkVar9.i = iIntValue2;
                                elxiVar2.copyOnWrite();
                                elxk elxkVar10 = (elxk) elxiVar2.instance;
                                elxkVar10.b |= 128;
                                elxkVar10.j = iIntValue3;
                                if (iIntValue2 > 0 || iIntValue3 > 0) {
                                    ((ekrd) ((ekrd) bxbe.b.g()).h("com/google/android/apps/messaging/shared/datamodel/layer/LoggingPlugin", "addIoCounters", 315, "LoggingPlugin.java")).K("%s %s r:%d, w:%d (cost %d)", dqusVar, ((dqov) dqtxVar2).a, Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue3), Integer.valueOf(((Integer) Map.EL.getOrDefault(map, "cost_millis", -1)).intValue() + ((Integer) Map.EL.getOrDefault(mapF2222, "cost_millis", -1)).intValue()));
                                }
                            } catch (Throwable th) {
                                ((ekrd) ((ekrd) ((ekrd) bxbe.b.j()).g(th)).h("com/google/android/apps/messaging/shared/datamodel/layer/LoggingPlugin", "addIoCounters", (char) 324, "LoggingPlugin.java")).q("error trying to log i/o counts");
                            }
                        }
                        ellg ellgVar = (ellg) ellh.a.createBuilder();
                        ellf ellfVar = ellf.DATABASE_OPERATION;
                        ellgVar.copyOnWrite();
                        ellh ellhVar = (ellh) ellgVar.instance;
                        ellhVar.j = ellfVar.f11do;
                        ellhVar.b |= 1;
                        elxk elxkVar11 = (elxk) elxiVar2.build();
                        ellgVar.copyOnWrite();
                        ellh ellhVar2 = (ellh) ellgVar.instance;
                        elxkVar11.getClass();
                        ellhVar2.bo = elxkVar11;
                        ellhVar2.f |= VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES;
                        aillVar.j(ellgVar);
                    }
                };
                break;
            case BEGIN_TRANSACTION:
                elxiVar.copyOnWrite();
                elxk elxkVar8 = (elxk) elxiVar.instance;
                elxkVar8.c = 6;
                elxkVar8.b = 1 | elxkVar8.b;
                final java.util.Map mapF2222 = ((apsg) this.d.b()).a() ? f() : null;
                final cogw cogwVar2222 = (cogw) this.f.b();
                final long millis2222 = cogwVar2222.d().toMillis();
                final long jA2222 = cogwVar2222.a();
                dqrzVar = new dqrz() { // from class: bxbc
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.dqrz
                    public final void a() {
                        java.util.Map map;
                        dqtx dqtxVar2 = dqtxVar;
                        dqov dqovVar = (dqov) dqtxVar2;
                        dqus dqusVar = dqovVar.b;
                        bxbe bxbeVar = this.a;
                        if (dqusVar == dqus.QUERY) {
                            bxbeVar.e.getAndDecrement();
                        }
                        long j = millis2222;
                        long j2 = jA2222;
                        cogw cogwVar22222 = cogwVar2222;
                        elxi elxiVar2 = elxiVar;
                        aill aillVar = (aill) bxbeVar.c.b();
                        int iIntValue = dqovVar.e.intValue();
                        elxiVar2.copyOnWrite();
                        elxk elxkVar52 = (elxk) elxiVar2.instance;
                        elxk elxkVar62 = elxk.a;
                        elxkVar52.b |= 4;
                        elxkVar52.e = iIntValue;
                        long jA22222 = cogwVar22222.a() - j2;
                        elxiVar2.copyOnWrite();
                        elxk elxkVar72 = (elxk) elxiVar2.instance;
                        elxkVar72.b |= 8;
                        elxkVar72.f = jA22222;
                        long millis22222 = cogwVar22222.d().toMillis() - j;
                        elxiVar2.copyOnWrite();
                        elxk elxkVar82 = (elxk) elxiVar2.instance;
                        elxkVar82.b |= 16;
                        elxkVar82.g = millis22222;
                        eygg eyggVar = bxbeVar.d;
                        java.util.Map mapF22222 = ((apsg) eyggVar.b()).a() ? bxbeVar.f() : null;
                        if (((apsg) eyggVar.b()).a() && (map = mapF2222) != null && mapF22222 != null) {
                            try {
                                int iIntValue2 = ((Integer) Map.EL.getOrDefault(mapF22222, "rchar", 0)).intValue() - ((Integer) Map.EL.getOrDefault(map, "rchar", 0)).intValue();
                                int iIntValue3 = ((Integer) Map.EL.getOrDefault(mapF22222, "wchar", 0)).intValue() - ((Integer) Map.EL.getOrDefault(map, "wchar", 0)).intValue();
                                elxiVar2.copyOnWrite();
                                elxk elxkVar9 = (elxk) elxiVar2.instance;
                                elxkVar9.b |= 64;
                                elxkVar9.i = iIntValue2;
                                elxiVar2.copyOnWrite();
                                elxk elxkVar10 = (elxk) elxiVar2.instance;
                                elxkVar10.b |= 128;
                                elxkVar10.j = iIntValue3;
                                if (iIntValue2 > 0 || iIntValue3 > 0) {
                                    ((ekrd) ((ekrd) bxbe.b.g()).h("com/google/android/apps/messaging/shared/datamodel/layer/LoggingPlugin", "addIoCounters", 315, "LoggingPlugin.java")).K("%s %s r:%d, w:%d (cost %d)", dqusVar, ((dqov) dqtxVar2).a, Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue3), Integer.valueOf(((Integer) Map.EL.getOrDefault(map, "cost_millis", -1)).intValue() + ((Integer) Map.EL.getOrDefault(mapF22222, "cost_millis", -1)).intValue()));
                                }
                            } catch (Throwable th) {
                                ((ekrd) ((ekrd) ((ekrd) bxbe.b.j()).g(th)).h("com/google/android/apps/messaging/shared/datamodel/layer/LoggingPlugin", "addIoCounters", (char) 324, "LoggingPlugin.java")).q("error trying to log i/o counts");
                            }
                        }
                        ellg ellgVar = (ellg) ellh.a.createBuilder();
                        ellf ellfVar = ellf.DATABASE_OPERATION;
                        ellgVar.copyOnWrite();
                        ellh ellhVar = (ellh) ellgVar.instance;
                        ellhVar.j = ellfVar.f11do;
                        ellhVar.b |= 1;
                        elxk elxkVar11 = (elxk) elxiVar2.build();
                        ellgVar.copyOnWrite();
                        ellh ellhVar2 = (ellh) ellgVar.instance;
                        elxkVar11.getClass();
                        ellhVar2.bo = elxkVar11;
                        ellhVar2.f |= VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES;
                        aillVar.j(ellgVar);
                    }
                };
                break;
            case END_TRANSACTION:
                elxiVar.copyOnWrite();
                elxk elxkVar9 = (elxk) elxiVar.instance;
                elxkVar9.c = 8;
                elxkVar9.b = 1 | elxkVar9.b;
                final java.util.Map mapF22222 = ((apsg) this.d.b()).a() ? f() : null;
                final cogw cogwVar22222 = (cogw) this.f.b();
                final long millis22222 = cogwVar22222.d().toMillis();
                final long jA22222 = cogwVar22222.a();
                dqrzVar = new dqrz() { // from class: bxbc
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.dqrz
                    public final void a() {
                        java.util.Map map;
                        dqtx dqtxVar2 = dqtxVar;
                        dqov dqovVar = (dqov) dqtxVar2;
                        dqus dqusVar = dqovVar.b;
                        bxbe bxbeVar = this.a;
                        if (dqusVar == dqus.QUERY) {
                            bxbeVar.e.getAndDecrement();
                        }
                        long j = millis22222;
                        long j2 = jA22222;
                        cogw cogwVar222222 = cogwVar22222;
                        elxi elxiVar2 = elxiVar;
                        aill aillVar = (aill) bxbeVar.c.b();
                        int iIntValue = dqovVar.e.intValue();
                        elxiVar2.copyOnWrite();
                        elxk elxkVar52 = (elxk) elxiVar2.instance;
                        elxk elxkVar62 = elxk.a;
                        elxkVar52.b |= 4;
                        elxkVar52.e = iIntValue;
                        long jA222222 = cogwVar222222.a() - j2;
                        elxiVar2.copyOnWrite();
                        elxk elxkVar72 = (elxk) elxiVar2.instance;
                        elxkVar72.b |= 8;
                        elxkVar72.f = jA222222;
                        long millis222222 = cogwVar222222.d().toMillis() - j;
                        elxiVar2.copyOnWrite();
                        elxk elxkVar82 = (elxk) elxiVar2.instance;
                        elxkVar82.b |= 16;
                        elxkVar82.g = millis222222;
                        eygg eyggVar = bxbeVar.d;
                        java.util.Map mapF222222 = ((apsg) eyggVar.b()).a() ? bxbeVar.f() : null;
                        if (((apsg) eyggVar.b()).a() && (map = mapF22222) != null && mapF222222 != null) {
                            try {
                                int iIntValue2 = ((Integer) Map.EL.getOrDefault(mapF222222, "rchar", 0)).intValue() - ((Integer) Map.EL.getOrDefault(map, "rchar", 0)).intValue();
                                int iIntValue3 = ((Integer) Map.EL.getOrDefault(mapF222222, "wchar", 0)).intValue() - ((Integer) Map.EL.getOrDefault(map, "wchar", 0)).intValue();
                                elxiVar2.copyOnWrite();
                                elxk elxkVar92 = (elxk) elxiVar2.instance;
                                elxkVar92.b |= 64;
                                elxkVar92.i = iIntValue2;
                                elxiVar2.copyOnWrite();
                                elxk elxkVar10 = (elxk) elxiVar2.instance;
                                elxkVar10.b |= 128;
                                elxkVar10.j = iIntValue3;
                                if (iIntValue2 > 0 || iIntValue3 > 0) {
                                    ((ekrd) ((ekrd) bxbe.b.g()).h("com/google/android/apps/messaging/shared/datamodel/layer/LoggingPlugin", "addIoCounters", 315, "LoggingPlugin.java")).K("%s %s r:%d, w:%d (cost %d)", dqusVar, ((dqov) dqtxVar2).a, Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue3), Integer.valueOf(((Integer) Map.EL.getOrDefault(map, "cost_millis", -1)).intValue() + ((Integer) Map.EL.getOrDefault(mapF222222, "cost_millis", -1)).intValue()));
                                }
                            } catch (Throwable th) {
                                ((ekrd) ((ekrd) ((ekrd) bxbe.b.j()).g(th)).h("com/google/android/apps/messaging/shared/datamodel/layer/LoggingPlugin", "addIoCounters", (char) 324, "LoggingPlugin.java")).q("error trying to log i/o counts");
                            }
                        }
                        ellg ellgVar = (ellg) ellh.a.createBuilder();
                        ellf ellfVar = ellf.DATABASE_OPERATION;
                        ellgVar.copyOnWrite();
                        ellh ellhVar = (ellh) ellgVar.instance;
                        ellhVar.j = ellfVar.f11do;
                        ellhVar.b |= 1;
                        elxk elxkVar11 = (elxk) elxiVar2.build();
                        ellgVar.copyOnWrite();
                        ellh ellhVar2 = (ellh) ellgVar.instance;
                        elxkVar11.getClass();
                        ellhVar2.bo = elxkVar11;
                        ellhVar2.f |= VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES;
                        aillVar.j(ellgVar);
                    }
                };
                break;
            case RAW_SQL:
                elxiVar.copyOnWrite();
                elxk elxkVar10 = (elxk) elxiVar.instance;
                elxkVar10.c = 7;
                elxkVar10.b = 1 | elxkVar10.b;
                final java.util.Map mapF222222 = ((apsg) this.d.b()).a() ? f() : null;
                final cogw cogwVar222222 = (cogw) this.f.b();
                final long millis222222 = cogwVar222222.d().toMillis();
                final long jA222222 = cogwVar222222.a();
                dqrzVar = new dqrz() { // from class: bxbc
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.dqrz
                    public final void a() {
                        java.util.Map map;
                        dqtx dqtxVar2 = dqtxVar;
                        dqov dqovVar = (dqov) dqtxVar2;
                        dqus dqusVar = dqovVar.b;
                        bxbe bxbeVar = this.a;
                        if (dqusVar == dqus.QUERY) {
                            bxbeVar.e.getAndDecrement();
                        }
                        long j = millis222222;
                        long j2 = jA222222;
                        cogw cogwVar2222222 = cogwVar222222;
                        elxi elxiVar2 = elxiVar;
                        aill aillVar = (aill) bxbeVar.c.b();
                        int iIntValue = dqovVar.e.intValue();
                        elxiVar2.copyOnWrite();
                        elxk elxkVar52 = (elxk) elxiVar2.instance;
                        elxk elxkVar62 = elxk.a;
                        elxkVar52.b |= 4;
                        elxkVar52.e = iIntValue;
                        long jA2222222 = cogwVar2222222.a() - j2;
                        elxiVar2.copyOnWrite();
                        elxk elxkVar72 = (elxk) elxiVar2.instance;
                        elxkVar72.b |= 8;
                        elxkVar72.f = jA2222222;
                        long millis2222222 = cogwVar2222222.d().toMillis() - j;
                        elxiVar2.copyOnWrite();
                        elxk elxkVar82 = (elxk) elxiVar2.instance;
                        elxkVar82.b |= 16;
                        elxkVar82.g = millis2222222;
                        eygg eyggVar = bxbeVar.d;
                        java.util.Map mapF2222222 = ((apsg) eyggVar.b()).a() ? bxbeVar.f() : null;
                        if (((apsg) eyggVar.b()).a() && (map = mapF222222) != null && mapF2222222 != null) {
                            try {
                                int iIntValue2 = ((Integer) Map.EL.getOrDefault(mapF2222222, "rchar", 0)).intValue() - ((Integer) Map.EL.getOrDefault(map, "rchar", 0)).intValue();
                                int iIntValue3 = ((Integer) Map.EL.getOrDefault(mapF2222222, "wchar", 0)).intValue() - ((Integer) Map.EL.getOrDefault(map, "wchar", 0)).intValue();
                                elxiVar2.copyOnWrite();
                                elxk elxkVar92 = (elxk) elxiVar2.instance;
                                elxkVar92.b |= 64;
                                elxkVar92.i = iIntValue2;
                                elxiVar2.copyOnWrite();
                                elxk elxkVar102 = (elxk) elxiVar2.instance;
                                elxkVar102.b |= 128;
                                elxkVar102.j = iIntValue3;
                                if (iIntValue2 > 0 || iIntValue3 > 0) {
                                    ((ekrd) ((ekrd) bxbe.b.g()).h("com/google/android/apps/messaging/shared/datamodel/layer/LoggingPlugin", "addIoCounters", 315, "LoggingPlugin.java")).K("%s %s r:%d, w:%d (cost %d)", dqusVar, ((dqov) dqtxVar2).a, Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue3), Integer.valueOf(((Integer) Map.EL.getOrDefault(map, "cost_millis", -1)).intValue() + ((Integer) Map.EL.getOrDefault(mapF2222222, "cost_millis", -1)).intValue()));
                                }
                            } catch (Throwable th) {
                                ((ekrd) ((ekrd) ((ekrd) bxbe.b.j()).g(th)).h("com/google/android/apps/messaging/shared/datamodel/layer/LoggingPlugin", "addIoCounters", (char) 324, "LoggingPlugin.java")).q("error trying to log i/o counts");
                            }
                        }
                        ellg ellgVar = (ellg) ellh.a.createBuilder();
                        ellf ellfVar = ellf.DATABASE_OPERATION;
                        ellgVar.copyOnWrite();
                        ellh ellhVar = (ellh) ellgVar.instance;
                        ellhVar.j = ellfVar.f11do;
                        ellhVar.b |= 1;
                        elxk elxkVar11 = (elxk) elxiVar2.build();
                        ellgVar.copyOnWrite();
                        ellh ellhVar2 = (ellh) ellgVar.instance;
                        elxkVar11.getClass();
                        ellhVar2.bo = elxkVar11;
                        ellhVar2.f |= VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES;
                        aillVar.j(ellgVar);
                    }
                };
                break;
            case EXECUTE_IN_TRANSACTION:
                elxiVar.copyOnWrite();
                elxk elxkVar11 = (elxk) elxiVar.instance;
                elxkVar11.c = 5;
                elxkVar11.b = 1 | elxkVar11.b;
                final java.util.Map mapF2222222 = ((apsg) this.d.b()).a() ? f() : null;
                final cogw cogwVar2222222 = (cogw) this.f.b();
                final long millis2222222 = cogwVar2222222.d().toMillis();
                final long jA2222222 = cogwVar2222222.a();
                dqrzVar = new dqrz() { // from class: bxbc
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.dqrz
                    public final void a() {
                        java.util.Map map;
                        dqtx dqtxVar2 = dqtxVar;
                        dqov dqovVar = (dqov) dqtxVar2;
                        dqus dqusVar = dqovVar.b;
                        bxbe bxbeVar = this.a;
                        if (dqusVar == dqus.QUERY) {
                            bxbeVar.e.getAndDecrement();
                        }
                        long j = millis2222222;
                        long j2 = jA2222222;
                        cogw cogwVar22222222 = cogwVar2222222;
                        elxi elxiVar2 = elxiVar;
                        aill aillVar = (aill) bxbeVar.c.b();
                        int iIntValue = dqovVar.e.intValue();
                        elxiVar2.copyOnWrite();
                        elxk elxkVar52 = (elxk) elxiVar2.instance;
                        elxk elxkVar62 = elxk.a;
                        elxkVar52.b |= 4;
                        elxkVar52.e = iIntValue;
                        long jA22222222 = cogwVar22222222.a() - j2;
                        elxiVar2.copyOnWrite();
                        elxk elxkVar72 = (elxk) elxiVar2.instance;
                        elxkVar72.b |= 8;
                        elxkVar72.f = jA22222222;
                        long millis22222222 = cogwVar22222222.d().toMillis() - j;
                        elxiVar2.copyOnWrite();
                        elxk elxkVar82 = (elxk) elxiVar2.instance;
                        elxkVar82.b |= 16;
                        elxkVar82.g = millis22222222;
                        eygg eyggVar = bxbeVar.d;
                        java.util.Map mapF22222222 = ((apsg) eyggVar.b()).a() ? bxbeVar.f() : null;
                        if (((apsg) eyggVar.b()).a() && (map = mapF2222222) != null && mapF22222222 != null) {
                            try {
                                int iIntValue2 = ((Integer) Map.EL.getOrDefault(mapF22222222, "rchar", 0)).intValue() - ((Integer) Map.EL.getOrDefault(map, "rchar", 0)).intValue();
                                int iIntValue3 = ((Integer) Map.EL.getOrDefault(mapF22222222, "wchar", 0)).intValue() - ((Integer) Map.EL.getOrDefault(map, "wchar", 0)).intValue();
                                elxiVar2.copyOnWrite();
                                elxk elxkVar92 = (elxk) elxiVar2.instance;
                                elxkVar92.b |= 64;
                                elxkVar92.i = iIntValue2;
                                elxiVar2.copyOnWrite();
                                elxk elxkVar102 = (elxk) elxiVar2.instance;
                                elxkVar102.b |= 128;
                                elxkVar102.j = iIntValue3;
                                if (iIntValue2 > 0 || iIntValue3 > 0) {
                                    ((ekrd) ((ekrd) bxbe.b.g()).h("com/google/android/apps/messaging/shared/datamodel/layer/LoggingPlugin", "addIoCounters", 315, "LoggingPlugin.java")).K("%s %s r:%d, w:%d (cost %d)", dqusVar, ((dqov) dqtxVar2).a, Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue3), Integer.valueOf(((Integer) Map.EL.getOrDefault(map, "cost_millis", -1)).intValue() + ((Integer) Map.EL.getOrDefault(mapF22222222, "cost_millis", -1)).intValue()));
                                }
                            } catch (Throwable th) {
                                ((ekrd) ((ekrd) ((ekrd) bxbe.b.j()).g(th)).h("com/google/android/apps/messaging/shared/datamodel/layer/LoggingPlugin", "addIoCounters", (char) 324, "LoggingPlugin.java")).q("error trying to log i/o counts");
                            }
                        }
                        ellg ellgVar = (ellg) ellh.a.createBuilder();
                        ellf ellfVar = ellf.DATABASE_OPERATION;
                        ellgVar.copyOnWrite();
                        ellh ellhVar = (ellh) ellgVar.instance;
                        ellhVar.j = ellfVar.f11do;
                        ellhVar.b |= 1;
                        elxk elxkVar112 = (elxk) elxiVar2.build();
                        ellgVar.copyOnWrite();
                        ellh ellhVar2 = (ellh) ellgVar.instance;
                        elxkVar112.getClass();
                        ellhVar2.bo = elxkVar112;
                        ellhVar2.f |= VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES;
                        aillVar.j(ellgVar);
                    }
                };
                break;
            case EXECUTE_IN_TRANSACTION_BODY:
                elxiVar.copyOnWrite();
                elxk elxkVar12 = (elxk) elxiVar.instance;
                elxkVar12.c = 9;
                elxkVar12.b = 1 | elxkVar12.b;
                final java.util.Map mapF22222222 = ((apsg) this.d.b()).a() ? f() : null;
                final cogw cogwVar22222222 = (cogw) this.f.b();
                final long millis22222222 = cogwVar22222222.d().toMillis();
                final long jA22222222 = cogwVar22222222.a();
                dqrzVar = new dqrz() { // from class: bxbc
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.dqrz
                    public final void a() {
                        java.util.Map map;
                        dqtx dqtxVar2 = dqtxVar;
                        dqov dqovVar = (dqov) dqtxVar2;
                        dqus dqusVar = dqovVar.b;
                        bxbe bxbeVar = this.a;
                        if (dqusVar == dqus.QUERY) {
                            bxbeVar.e.getAndDecrement();
                        }
                        long j = millis22222222;
                        long j2 = jA22222222;
                        cogw cogwVar222222222 = cogwVar22222222;
                        elxi elxiVar2 = elxiVar;
                        aill aillVar = (aill) bxbeVar.c.b();
                        int iIntValue = dqovVar.e.intValue();
                        elxiVar2.copyOnWrite();
                        elxk elxkVar52 = (elxk) elxiVar2.instance;
                        elxk elxkVar62 = elxk.a;
                        elxkVar52.b |= 4;
                        elxkVar52.e = iIntValue;
                        long jA222222222 = cogwVar222222222.a() - j2;
                        elxiVar2.copyOnWrite();
                        elxk elxkVar72 = (elxk) elxiVar2.instance;
                        elxkVar72.b |= 8;
                        elxkVar72.f = jA222222222;
                        long millis222222222 = cogwVar222222222.d().toMillis() - j;
                        elxiVar2.copyOnWrite();
                        elxk elxkVar82 = (elxk) elxiVar2.instance;
                        elxkVar82.b |= 16;
                        elxkVar82.g = millis222222222;
                        eygg eyggVar = bxbeVar.d;
                        java.util.Map mapF222222222 = ((apsg) eyggVar.b()).a() ? bxbeVar.f() : null;
                        if (((apsg) eyggVar.b()).a() && (map = mapF22222222) != null && mapF222222222 != null) {
                            try {
                                int iIntValue2 = ((Integer) Map.EL.getOrDefault(mapF222222222, "rchar", 0)).intValue() - ((Integer) Map.EL.getOrDefault(map, "rchar", 0)).intValue();
                                int iIntValue3 = ((Integer) Map.EL.getOrDefault(mapF222222222, "wchar", 0)).intValue() - ((Integer) Map.EL.getOrDefault(map, "wchar", 0)).intValue();
                                elxiVar2.copyOnWrite();
                                elxk elxkVar92 = (elxk) elxiVar2.instance;
                                elxkVar92.b |= 64;
                                elxkVar92.i = iIntValue2;
                                elxiVar2.copyOnWrite();
                                elxk elxkVar102 = (elxk) elxiVar2.instance;
                                elxkVar102.b |= 128;
                                elxkVar102.j = iIntValue3;
                                if (iIntValue2 > 0 || iIntValue3 > 0) {
                                    ((ekrd) ((ekrd) bxbe.b.g()).h("com/google/android/apps/messaging/shared/datamodel/layer/LoggingPlugin", "addIoCounters", 315, "LoggingPlugin.java")).K("%s %s r:%d, w:%d (cost %d)", dqusVar, ((dqov) dqtxVar2).a, Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue3), Integer.valueOf(((Integer) Map.EL.getOrDefault(map, "cost_millis", -1)).intValue() + ((Integer) Map.EL.getOrDefault(mapF222222222, "cost_millis", -1)).intValue()));
                                }
                            } catch (Throwable th) {
                                ((ekrd) ((ekrd) ((ekrd) bxbe.b.j()).g(th)).h("com/google/android/apps/messaging/shared/datamodel/layer/LoggingPlugin", "addIoCounters", (char) 324, "LoggingPlugin.java")).q("error trying to log i/o counts");
                            }
                        }
                        ellg ellgVar = (ellg) ellh.a.createBuilder();
                        ellf ellfVar = ellf.DATABASE_OPERATION;
                        ellgVar.copyOnWrite();
                        ellh ellhVar = (ellh) ellgVar.instance;
                        ellhVar.j = ellfVar.f11do;
                        ellhVar.b |= 1;
                        elxk elxkVar112 = (elxk) elxiVar2.build();
                        ellgVar.copyOnWrite();
                        ellh ellhVar2 = (ellh) ellgVar.instance;
                        elxkVar112.getClass();
                        ellhVar2.bo = elxkVar112;
                        ellhVar2.f |= VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES;
                        aillVar.j(ellgVar);
                    }
                };
                break;
            case OPEN:
                if (!this.g.a()) {
                    dqrzVar = new dqrz() { // from class: bxbb
                        @Override // defpackage.dqrz
                        public final void a() {
                        }
                    };
                    break;
                } else {
                    dqrzVar = new dqrz() { // from class: bxba
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.dqrz
                        public final void a() {
                            aill aillVar = (aill) this.a.c.b();
                            dqsy dqsyVar = ((dqov) dqtxVar).c;
                            Cursor cursorRawQuery = ((bwzy) dqsyVar).i().rawQuery("SELECT tbl_name FROM sqlite_master WHERE type = 'table'", null);
                            while (cursorRawQuery.moveToNext()) {
                                try {
                                    String string2 = cursorRawQuery.getString(0);
                                    try {
                                        cursorRawQuery = ((bwzy) dqsyVar).i().rawQuery(a.v(string2, "SELECT COUNT(*) FROM "), null);
                                        try {
                                            i = cursorRawQuery.moveToFirst() ? cursorRawQuery.getInt(0) : -1;
                                            if (cursorRawQuery != null) {
                                                cursorRawQuery.close();
                                            }
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    } catch (SQLiteException e) {
                                        ((ekrd) ((ekrd) ((ekrd) bxbe.a.j()).g(e)).h("com/google/android/apps/messaging/shared/datamodel/layer/LoggingPlugin", "logTableStats", 253, "LoggingPlugin.java")).t("error querying for count on table %s", string2);
                                    }
                                    elxi elxiVar2 = (elxi) elxk.a.createBuilder();
                                    elxiVar2.copyOnWrite();
                                    elxk elxkVar13 = (elxk) elxiVar2.instance;
                                    elxkVar13.c = 1;
                                    elxkVar13.b |= 1;
                                    String str = "rowcount-" + cursorRawQuery.getString(0);
                                    elxiVar2.copyOnWrite();
                                    elxk elxkVar14 = (elxk) elxiVar2.instance;
                                    elxkVar14.b |= 2;
                                    elxkVar14.d = str;
                                    elxiVar2.copyOnWrite();
                                    elxk elxkVar15 = (elxk) elxiVar2.instance;
                                    elxkVar15.b |= 4;
                                    elxkVar15.e = i;
                                    ellg ellgVar = (ellg) ellh.a.createBuilder();
                                    ellf ellfVar = ellf.DATABASE_OPERATION;
                                    ellgVar.copyOnWrite();
                                    ellh ellhVar = (ellh) ellgVar.instance;
                                    ellhVar.j = ellfVar.f11do;
                                    ellhVar.b |= 1;
                                    elxk elxkVar16 = (elxk) elxiVar2.build();
                                    ellgVar.copyOnWrite();
                                    ellh ellhVar2 = (ellh) ellgVar.instance;
                                    elxkVar16.getClass();
                                    ellhVar2.bo = elxkVar16;
                                    ellhVar2.f |= VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES;
                                    aillVar.j(ellgVar);
                                } finally {
                                    if (cursorRawQuery != null) {
                                        try {
                                            cursorRawQuery.close();
                                        } catch (Throwable th2) {
                                            th.addSuppressed(th2);
                                        }
                                    }
                                }
                            }
                            if (cursorRawQuery != null) {
                                cursorRawQuery.close();
                            }
                        }
                    };
                    break;
                }
            default:
                final java.util.Map mapF222222222 = ((apsg) this.d.b()).a() ? f() : null;
                final cogw cogwVar222222222 = (cogw) this.f.b();
                final long millis222222222 = cogwVar222222222.d().toMillis();
                final long jA222222222 = cogwVar222222222.a();
                dqrzVar = new dqrz() { // from class: bxbc
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.dqrz
                    public final void a() {
                        java.util.Map map;
                        dqtx dqtxVar2 = dqtxVar;
                        dqov dqovVar = (dqov) dqtxVar2;
                        dqus dqusVar = dqovVar.b;
                        bxbe bxbeVar = this.a;
                        if (dqusVar == dqus.QUERY) {
                            bxbeVar.e.getAndDecrement();
                        }
                        long j = millis222222222;
                        long j2 = jA222222222;
                        cogw cogwVar2222222222 = cogwVar222222222;
                        elxi elxiVar2 = elxiVar;
                        aill aillVar = (aill) bxbeVar.c.b();
                        int iIntValue = dqovVar.e.intValue();
                        elxiVar2.copyOnWrite();
                        elxk elxkVar52 = (elxk) elxiVar2.instance;
                        elxk elxkVar62 = elxk.a;
                        elxkVar52.b |= 4;
                        elxkVar52.e = iIntValue;
                        long jA2222222222 = cogwVar2222222222.a() - j2;
                        elxiVar2.copyOnWrite();
                        elxk elxkVar72 = (elxk) elxiVar2.instance;
                        elxkVar72.b |= 8;
                        elxkVar72.f = jA2222222222;
                        long millis2222222222 = cogwVar2222222222.d().toMillis() - j;
                        elxiVar2.copyOnWrite();
                        elxk elxkVar82 = (elxk) elxiVar2.instance;
                        elxkVar82.b |= 16;
                        elxkVar82.g = millis2222222222;
                        eygg eyggVar = bxbeVar.d;
                        java.util.Map mapF2222222222 = ((apsg) eyggVar.b()).a() ? bxbeVar.f() : null;
                        if (((apsg) eyggVar.b()).a() && (map = mapF222222222) != null && mapF2222222222 != null) {
                            try {
                                int iIntValue2 = ((Integer) Map.EL.getOrDefault(mapF2222222222, "rchar", 0)).intValue() - ((Integer) Map.EL.getOrDefault(map, "rchar", 0)).intValue();
                                int iIntValue3 = ((Integer) Map.EL.getOrDefault(mapF2222222222, "wchar", 0)).intValue() - ((Integer) Map.EL.getOrDefault(map, "wchar", 0)).intValue();
                                elxiVar2.copyOnWrite();
                                elxk elxkVar92 = (elxk) elxiVar2.instance;
                                elxkVar92.b |= 64;
                                elxkVar92.i = iIntValue2;
                                elxiVar2.copyOnWrite();
                                elxk elxkVar102 = (elxk) elxiVar2.instance;
                                elxkVar102.b |= 128;
                                elxkVar102.j = iIntValue3;
                                if (iIntValue2 > 0 || iIntValue3 > 0) {
                                    ((ekrd) ((ekrd) bxbe.b.g()).h("com/google/android/apps/messaging/shared/datamodel/layer/LoggingPlugin", "addIoCounters", 315, "LoggingPlugin.java")).K("%s %s r:%d, w:%d (cost %d)", dqusVar, ((dqov) dqtxVar2).a, Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue3), Integer.valueOf(((Integer) Map.EL.getOrDefault(map, "cost_millis", -1)).intValue() + ((Integer) Map.EL.getOrDefault(mapF2222222222, "cost_millis", -1)).intValue()));
                                }
                            } catch (Throwable th) {
                                ((ekrd) ((ekrd) ((ekrd) bxbe.b.j()).g(th)).h("com/google/android/apps/messaging/shared/datamodel/layer/LoggingPlugin", "addIoCounters", (char) 324, "LoggingPlugin.java")).q("error trying to log i/o counts");
                            }
                        }
                        ellg ellgVar = (ellg) ellh.a.createBuilder();
                        ellf ellfVar = ellf.DATABASE_OPERATION;
                        ellgVar.copyOnWrite();
                        ellh ellhVar = (ellh) ellgVar.instance;
                        ellhVar.j = ellfVar.f11do;
                        ellhVar.b |= 1;
                        elxk elxkVar112 = (elxk) elxiVar2.build();
                        ellgVar.copyOnWrite();
                        ellh ellhVar2 = (ellh) ellgVar.instance;
                        elxkVar112.getClass();
                        ellhVar2.bo = elxkVar112;
                        ellhVar2.f |= VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES;
                        aillVar.j(ellgVar);
                    }
                };
                break;
        }
        return new Closeable() { // from class: bxbd
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                dqrzVar.a();
            }
        };
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bxam
    public final boolean o() {
        Boolean bool = true;
        bool.getClass();
        long jLongValue = ((Long) this.h.b()).longValue();
        return jLongValue > 0 && ((double) ThreadLocalRandom.current().nextLong(jLongValue)) == 0.0d;
    }

    @Override // defpackage.bxam
    public final /* synthetic */ void n(SQLiteDatabase sQLiteDatabase) {
    }

    @Override // defpackage.bxam
    public final Cursor a(Cursor cursor, dqtx dqtxVar) {
        return cursor;
    }
}
