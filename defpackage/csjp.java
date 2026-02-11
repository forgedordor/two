package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.util.p2p.ClassificationResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class csjp extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ MessageIdType c;
    final /* synthetic */ csjq d;
    final /* synthetic */ List e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public csjp(MessageIdType messageIdType, csjq csjqVar, List list, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = messageIdType;
        this.d = csjqVar;
        this.e = list;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((csjp) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v35, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0141, code lost:
    
        if (r0.b(r11, r19) == r10) goto L56;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008c  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objB;
        csch cschVar;
        Object objB2;
        Object next;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            MessageIdType messageIdType = this.c;
            if (messageIdType.c()) {
                ekrw ekrwVarJ = csjq.b.j();
                ekrwVarJ.X(eksq.a, "BugleSpam");
                ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/util/spam/lingua/LinguaSpamEnforcement$enforceResult$1", "invokeSuspend", 42, "LinguaSpamEnforcement.kt")).q("Null or empty messageId, skipping Lingua enforcement");
                return fctx.a;
            }
            cscs cscsVar = (cscs) this.d.d.b();
            this.b = 1;
            objB = cscsVar.b(messageIdType, this);
            if (objB != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i != 2) {
                fctl.b(obj);
                return fctx.a;
            }
            Object obj2 = this.a;
            fctl.b(obj);
            cschVar = obj2;
            objB2 = obj;
            if (!((Boolean) objB2).booleanValue()) {
                List list = this.e;
                if (list == null || list.isEmpty()) {
                    ekrw ekrwVarE = csjq.b.e();
                    ekrwVarE.X(eksq.a, "BugleSpam");
                    ekrd ekrdVar = (ekrd) ekrwVarE;
                    ekrdVar.X(cqnc.b, this.c);
                    ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/util/spam/lingua/LinguaSpamEnforcement$enforceResult$1", "invokeSuspend", 60, "LinguaSpamEnforcement.kt")).q("No classification found.");
                    return fctx.a;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : list) {
                    if (((ClassificationResult) obj3).c() == 1) {
                        arrayList.add(obj3);
                    }
                }
                Iterator it = arrayList.iterator();
                if (it.hasNext()) {
                    next = it.next();
                    if (it.hasNext()) {
                        float fA = ((ClassificationResult) next).a();
                        do {
                            Object next2 = it.next();
                            float fA2 = ((ClassificationResult) next2).a();
                            int iCompare = Float.compare(fA, fA2);
                            if (iCompare < 0) {
                                fA = fA2;
                            }
                            if (iCompare < 0) {
                                next = next2;
                            }
                        } while (it.hasNext());
                    }
                } else {
                    next = null;
                }
                ClassificationResult classificationResult = (ClassificationResult) next;
                if (classificationResult != null) {
                    Double d = (Double) csjq.a.e();
                    double dA = classificationResult.a();
                    if (dA > d.doubleValue()) {
                        csev csevVar = new csev(cschVar, new csdd(eoff.SPAM, new csdo(dA), null, null, null, 28), csdl.e, eoeo.MESSAGE_RECEIPT, null, false, 48);
                        cseu cseuVar = (cseu) this.d.c.b();
                        this.a = null;
                        this.b = 3;
                    }
                }
            }
            return fctx.a;
        }
        fctl.b(obj);
        objB = obj;
        csch cschVar2 = (csch) objB;
        if (cschVar2 != null) {
            csek csekVar = (csek) this.d.e.b();
            this.a = cschVar2;
            this.b = 2;
            cschVar = cschVar2;
            objB2 = csek.b(csekVar, cschVar, null, null, null, false, null, null, this, 190);
            if (objB2 != fcylVar) {
                if (!((Boolean) objB2).booleanValue()) {
                }
            }
            return fcylVar;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new csjp(this.c, this.d, this.e, fcxyVar);
    }
}
