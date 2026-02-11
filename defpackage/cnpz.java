package defpackage;

import android.database.Cursor;
import android.provider.Telephony;
import j$.util.DesugarCollections;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cnpz {
    private static final String[] a = {"subject", "creator"};
    private static final ekrg b = ekrg.c("com/google/android/apps/messaging/shared/telephony/analytics/SmsSubjectLogger");
    private static final ekhx c = ekfv.f(fcva.g(' ', '@', '.', ',', ':', '-', '(', ')', '+', '[', ']', '{', '}', '<', '>'));
    private final fcsu d;
    private final fcsu e;
    private final fcsu f;
    private final fcsu g;
    private final fdjx h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cnpz(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fdjx fdjxVar) {
        fcsuVar.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fdjxVar.getClass();
        this.d = fcsuVar;
        this.e = fcsuVar2;
        this.f = fcsuVar3;
        this.g = fcsuVar4;
        this.h = fdjxVar;
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        cnpy cnpyVar;
        if (fcxyVar instanceof cnpy) {
            cnpyVar = (cnpy) fcxyVar;
            int i = cnpyVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cnpyVar.c = i - Integer.MIN_VALUE;
            } else {
                cnpyVar = new cnpy(this, fcxyVar);
            }
        }
        Object objHJ = cnpyVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cnpyVar.c;
        if (i2 == 0) {
            fctl.b(objHJ);
            if (!((cnmc) this.g.b()).a()) {
                ((ekrd) b.h().h("com/google/android/apps/messaging/shared/telephony/analytics/SmsSubjectLogger", "logSmsSubjects", 35, "SmsSubjectLogger.kt")).q("Insufficient permissions for SMS subject logger");
                return fctx.a;
            }
            fcyh fcyhVarB = auus.b(((egxv) this.d.b()).b(Telephony.Sms.CONTENT_URI, a, "(subject IS NOT NULL AND subject != \"\")", null, "date DESC"), this.h);
            cnpyVar.c = 1;
            objHJ = ((fdme) fcyhVarB).hJ(cnpyVar);
            if (objHJ == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objHJ);
        }
        Closeable closeable = (Closeable) objHJ;
        try {
            Cursor cursor = (Cursor) closeable;
            cursor.getClass();
            int count = cursor.getCount();
            ArrayList arrayList = new ArrayList();
            ((ekrd) b.h().h("com/google/android/apps/messaging/shared/telephony/analytics/SmsSubjectLogger", "processSubjects", 58, "SmsSubjectLogger.kt")).r("Found [%s] non-null SMS subjects", count);
            if (count > 0) {
                while (cursor.moveToNext() && arrayList.size() < 5) {
                    String string = cursor.getString(0);
                    avoi avoiVarA = ((avoj) this.e.b()).a(c);
                    string.getClass();
                    ArrayList arrayList2 = new ArrayList(string.length());
                    for (int i3 = 0; i3 < string.length(); i3++) {
                        arrayList2.add(Character.valueOf(avoiVarA.a(string.charAt(i3))));
                    }
                    String strAF = fcva.aF(arrayList2, "", null, null, null, 62);
                    String string2 = cursor.getString(1);
                    eobc eobcVar = (eobc) eobd.a.createBuilder();
                    eobcVar.getClass();
                    eobcVar.copyOnWrite();
                    eobd eobdVar = (eobd) eobcVar.instance;
                    eobdVar.b |= 1;
                    eobdVar.c = strAF;
                    if (string2 != null) {
                        eobcVar.copyOnWrite();
                        eobd eobdVar2 = (eobd) eobcVar.instance;
                        eobdVar2.b |= 2;
                        eobdVar2.d = string2;
                    }
                    evsn evsnVarBuild = eobcVar.build();
                    evsnVarBuild.getClass();
                    arrayList.add((eobd) evsnVarBuild);
                }
            }
            fcti fctiVar = new fcti(Integer.valueOf(count), fcva.ao(arrayList));
            fczl.a(closeable, null);
            int iIntValue = ((Number) fctiVar.a).intValue();
            List list = (List) fctiVar.b;
            ellg ellgVar = (ellg) ellh.a.createBuilder();
            ellgVar.getClass();
            elgr.g(ellf.SMS_SUBJECT_REPORT_EVENT, ellgVar);
            eobb eobbVar = (eobb) eobe.a.createBuilder();
            eobbVar.getClass();
            int iA = cnma.a(iIntValue);
            eobbVar.copyOnWrite();
            eobe eobeVar = (eobe) eobbVar.instance;
            eobeVar.c = iA - 1;
            eobeVar.b |= 1;
            DesugarCollections.unmodifiableList(eobeVar.d).getClass();
            list.getClass();
            eobbVar.copyOnWrite();
            eobe eobeVar2 = (eobe) eobbVar.instance;
            evtg evtgVar = eobeVar2.d;
            if (!evtgVar.c()) {
                eobeVar2.d = evsn.mutableCopy(evtgVar);
            }
            evpz.addAll(list, eobeVar2.d);
            evsn evsnVarBuild2 = eobbVar.build();
            evsnVarBuild2.getClass();
            ellgVar.copyOnWrite();
            ellh ellhVar = (ellh) ellgVar.instance;
            ellhVar.bK = (eobe) evsnVarBuild2;
            ellhVar.g |= 16777216;
            evsf builder = elgr.a(ellgVar).toBuilder();
            builder.getClass();
            ((aill) this.f.b()).n((ellg) builder);
            return fctx.a;
        } finally {
        }
    }
}
