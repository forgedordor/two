package defpackage;

import android.database.Cursor;
import android.text.TextUtils;
import android.util.Log;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class qkz {
    private static final String a = qas.d("EnqueueRunnable");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0279 A[Catch: all -> 0x03aa, TryCatch #5 {all -> 0x03aa, blocks: (B:177:0x035d, B:68:0x0145, B:70:0x0149, B:73:0x014e, B:75:0x0152, B:76:0x0156, B:78:0x015c, B:80:0x016a, B:84:0x0172, B:85:0x017d, B:87:0x0183, B:133:0x026d, B:134:0x0273, B:136:0x0279, B:140:0x0287, B:146:0x0298, B:150:0x02a3, B:153:0x02c9, B:155:0x02ce, B:157:0x02d2, B:160:0x02fc, B:162:0x0305, B:163:0x030e, B:164:0x030f, B:166:0x031e, B:168:0x0341, B:170:0x0346, B:171:0x034d, B:174:0x0354, B:175:0x035b, B:142:0x028e, B:143:0x0290, B:144:0x0293, B:145:0x0296, B:89:0x0199, B:90:0x01a6, B:92:0x01ac, B:99:0x01e9, B:101:0x01f1, B:105:0x01fa, B:111:0x0207, B:108:0x0201, B:114:0x0216, B:115:0x021c, B:116:0x021d, B:122:0x0231, B:123:0x023d, B:125:0x0243, B:126:0x024f, B:127:0x0252, B:183:0x0374, B:184:0x039f, B:186:0x03a1, B:187:0x03a9, B:29:0x00a9, B:31:0x00af, B:152:0x02be, B:159:0x02f0, B:93:0x01d8, B:95:0x01de, B:167:0x0336), top: B:194:0x00a9, inners: #0, #1, #2, #3, #4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(qdl qdlVar) {
        WorkDatabase workDatabase;
        pff pffVarA;
        Cursor cursorA;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        WorkDatabase workDatabase2;
        boolean z5;
        boolean z6;
        boolean z7;
        int i;
        HashSet hashSet = new HashSet();
        List list = qdlVar.e;
        hashSet.addAll(list);
        HashSet hashSet2 = new HashSet();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (hashSet2.contains((String) it.next())) {
                throw new IllegalStateException(a.h(qdlVar, "WorkContinuation has cycles (", ")"));
            }
        }
        hashSet.removeAll(list);
        qee qeeVar = qdlVar.a;
        WorkDatabase workDatabase3 = qeeVar.e;
        workDatabase3.n();
        try {
            pzd pzdVar = qeeVar.d;
            workDatabase3.getClass();
            pzdVar.getClass();
            List listI = fcva.i(qdlVar);
            int i2 = 0;
            while (!listI.isEmpty()) {
                List list2 = ((qdl) fcva.u(listI)).d;
                list2.getClass();
                if (list2.isEmpty()) {
                    i = 0;
                } else {
                    Iterator it2 = list2.iterator();
                    i = 0;
                    while (it2.hasNext()) {
                        if (((qbu) it2.next()).b.l.b() && (i = i + 1) < 0) {
                            fcva.l();
                        }
                    }
                }
                i2 += i;
            }
            if (i2 != 0) {
                pex pexVar = ((qkk) workDatabase3.D()).a;
                pffVarA = pff.a("Select COUNT(*) FROM workspec WHERE LENGTH(content_uri_triggers)<>0 AND state NOT IN (2, 3, 5)", 0);
                pexVar.m();
                cursorA = phn.a(pexVar, pffVarA, false);
                try {
                    try {
                        int i3 = cursorA.moveToFirst() ? cursorA.getInt(0) : 0;
                        cursorA.close();
                        pffVarA.j();
                        if (i3 + i2 > 8) {
                            throw new IllegalArgumentException("Too many workers with contentUriTriggers are enqueued:\ncontentUriTrigger workers limit: 8;\nalready enqueued count: " + i3 + ";\ncurrent enqueue operation count: " + i2 + ".\nTo address this issue you can: \n1. enqueue less workers or batch some of workers with content uri triggers together;\n2. increase limit via Configuration.Builder.setContentUriTriggerWorkersLimit;\nPlease beware that workers with content uri triggers immediately occupy slots in JobScheduler so no updates to content uris are missed.");
                        }
                    } finally {
                    }
                } catch (Throwable th) {
                    th = th;
                    workDatabase.o();
                    throw th;
                }
            }
            String[] strArr = (String[]) new HashSet().toArray(new String[0]);
            qee qeeVar2 = qdlVar.a;
            qbj qbjVar = qeeVar2.d.l;
            long jCurrentTimeMillis = System.currentTimeMillis();
            WorkDatabase workDatabase4 = qeeVar2.e;
            boolean z8 = strArr != null && strArr.length > 0;
            if (z8) {
                z3 = true;
                z = false;
                z2 = false;
                for (String str : strArr) {
                    qjn qjnVarB = workDatabase4.D().b(str);
                    if (qjnVarB == null) {
                        qas.c();
                        Log.e(a, a.a(str, "Prerequisite ", " doesn't exist; not enqueuing"));
                        workDatabase = workDatabase3;
                        break;
                    } else {
                        qbo qboVar = qjnVarB.d;
                        z3 &= qboVar == qbo.c;
                        if (qboVar == qbo.d) {
                            z2 = true;
                        } else if (qboVar == qbo.f) {
                            z = true;
                        }
                    }
                }
            } else {
                z = false;
                z2 = false;
                z3 = true;
            }
            String str2 = qdlVar.b;
            boolean zIsEmpty = TextUtils.isEmpty(str2);
            if (zIsEmpty || z8) {
                workDatabase = workDatabase3;
                z4 = zIsEmpty;
                workDatabase2 = workDatabase4;
                z5 = z;
                z6 = false;
                for (qbu qbuVar : qdlVar.d) {
                    qjn qjnVar = qbuVar.b;
                    if (!z8 || z3) {
                        qjnVar.p = jCurrentTimeMillis;
                    } else if (z2) {
                        qjnVar.d = qbo.d;
                    } else {
                        qjnVar.d = z5 ? qbo.f : qbo.e;
                    }
                    boolean z9 = z6 | (!(qjnVar.d != qbo.a));
                    qjo qjoVarD = workDatabase2.D();
                    qjn qjnVarA = qla.a(qeeVar2.f, qjnVar);
                    pex pexVar2 = ((qkk) qjoVarD).a;
                    pexVar2.m();
                    pexVar2.n();
                    try {
                        ((qkk) qjoVarD).b.a(qjnVarA);
                        pexVar2.q();
                        pexVar2.o();
                        if (z8) {
                            int length = strArr.length;
                            int i4 = 0;
                            while (i4 < length) {
                                int i5 = length;
                                qic qicVar = new qic(qbuVar.a(), strArr[i4]);
                                qid qidVarX = workDatabase2.x();
                                pex pexVar3 = ((qif) qidVarX).a;
                                pexVar3.m();
                                pexVar3.n();
                                try {
                                    ((qif) qidVarX).b.a(qicVar);
                                    pexVar3.q();
                                    pexVar3.o();
                                    i4++;
                                    length = i5;
                                } catch (Throwable th2) {
                                    ((qif) qidVarX).a.o();
                                    throw th2;
                                }
                            }
                        }
                        workDatabase2.E().b(qbuVar.a(), qbuVar.c);
                        if (!z4) {
                            qiy qiyVarB = workDatabase2.B();
                            qix qixVar = new qix(str2, qbuVar.a());
                            pex pexVar4 = ((qja) qiyVarB).a;
                            pexVar4.m();
                            pexVar4.n();
                            try {
                                ((qja) qiyVarB).b.a(qixVar);
                                pexVar4.q();
                                pexVar4.o();
                            } catch (Throwable th3) {
                                ((qja) qiyVarB).a.o();
                                throw th3;
                            }
                        }
                        z6 = z9;
                    } catch (Throwable th4) {
                        ((qkk) qjoVarD).a.o();
                        throw th4;
                    }
                }
                z7 = z6;
            } else {
                List listE = workDatabase4.D().e(str2);
                if (!listE.isEmpty()) {
                    pzz pzzVar = qdlVar.c;
                    workDatabase = workDatabase3;
                    if (pzzVar == pzz.c || pzzVar == pzz.d) {
                        qid qidVarX2 = workDatabase4.x();
                        List arrayList = new ArrayList();
                        Iterator it3 = listE.iterator();
                        while (it3.hasNext()) {
                            qid qidVar = qidVarX2;
                            qjk qjkVar = (qjk) it3.next();
                            boolean z10 = zIsEmpty;
                            String str3 = qjkVar.a;
                            WorkDatabase workDatabase5 = workDatabase4;
                            Iterator it4 = it3;
                            pffVarA = pff.a("SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?", 1);
                            pffVarA.g(1, str3);
                            pex pexVar5 = ((qif) qidVar).a;
                            pexVar5.m();
                            boolean z11 = z;
                            cursorA = phn.a(pexVar5, pffVarA, false);
                            try {
                                if (!(cursorA.moveToFirst() && cursorA.getInt(0) != 0)) {
                                    qbo qboVar2 = qjkVar.b;
                                    z3 &= qboVar2 == qbo.c;
                                    if (qboVar2 == qbo.d) {
                                        z2 = true;
                                    } else if (qboVar2 == qbo.f) {
                                        z11 = true;
                                    }
                                    arrayList.add(str3);
                                }
                                zIsEmpty = z10;
                                qidVarX2 = qidVar;
                                workDatabase4 = workDatabase5;
                                it3 = it4;
                                z = z11;
                            } finally {
                            }
                        }
                        z4 = zIsEmpty;
                        workDatabase2 = workDatabase4;
                        boolean z12 = z;
                        if (pzzVar == pzz.d) {
                            if (z12 || z2) {
                                qjo qjoVarD2 = workDatabase2.D();
                                Iterator it5 = qjoVarD2.e(str2).iterator();
                                while (it5.hasNext()) {
                                    qjoVarD2.f(((qjk) it5.next()).a);
                                }
                                arrayList = Collections.EMPTY_LIST;
                            }
                            z2 = false;
                            z12 = false;
                        }
                        strArr = (String[]) arrayList.toArray(strArr);
                        z8 = strArr.length > 0;
                        z6 = false;
                        z5 = z12;
                    } else {
                        if (pzzVar == pzz.b) {
                            Iterator it6 = listE.iterator();
                            while (it6.hasNext()) {
                                qbo qboVar3 = ((qjk) it6.next()).b;
                                Iterator it7 = it6;
                                if (qboVar3 != qbo.a && qboVar3 != qbo.b) {
                                    it6 = it7;
                                }
                                z7 = false;
                            }
                        }
                        qky.c(str2, qeeVar2);
                        qjo qjoVarD3 = workDatabase4.D();
                        Iterator it8 = listE.iterator();
                        while (it8.hasNext()) {
                            qjoVarD3.f(((qjk) it8.next()).a);
                        }
                        z4 = zIsEmpty;
                        workDatabase2 = workDatabase4;
                        z5 = z;
                        z6 = true;
                    }
                }
                while (r5.hasNext()) {
                }
                z7 = z6;
            }
            qdlVar.g = true;
            workDatabase.q();
            workDatabase.o();
            if (z7) {
                qcz.a(qeeVar.d, qeeVar.e, qeeVar.f);
            }
        } catch (Throwable th5) {
            th = th5;
            workDatabase = workDatabase3;
        }
    }
}
