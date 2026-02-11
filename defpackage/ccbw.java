package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class ccbw implements ccbo {
    private final cbzh a;
    private final ccpm b;
    private final cbqj c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ccbw(cbzh cbzhVar, ccpm ccpmVar, cbqj cbqjVar) {
        ccpmVar.getClass();
        cbqjVar.getClass();
        this.a = cbzhVar;
        this.b = ccpmVar;
        this.c = cbqjVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:20:0x0048 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ea A[Catch: all -> 0x0048, TRY_LEAVE, TryCatch #0 {all -> 0x0048, blocks: (B:13:0x002c, B:51:0x00db, B:53:0x00ea, B:56:0x00ff, B:57:0x010a, B:18:0x003f), top: B:71:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ff A[Catch: all -> 0x0048, TRY_ENTER, TryCatch #0 {all -> 0x0048, blocks: (B:13:0x002c, B:51:0x00db, B:53:0x00ea, B:56:0x00ff, B:57:0x010a, B:18:0x003f), top: B:71:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r11v0, types: [epun] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r11v3 */
    @Override // defpackage.ccbo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(cbwd cbwdVar, epun epunVar, fcxy fcxyVar) throws Throwable {
        ccbv ccbvVar;
        eieu eieuVarH;
        String strE;
        Object objB;
        cbwd cbwdVar2;
        String str;
        eieu eieuVar;
        ConversationIdType conversationIdTypeA;
        if (fcxyVar instanceof ccbv) {
            ccbvVar = (ccbv) fcxyVar;
            int i = ccbvVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ccbvVar.c = i - Integer.MIN_VALUE;
            } else {
                ccbvVar = new ccbv(this, fcxyVar);
            }
        }
        Object obj = ccbvVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ccbvVar.c;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                if (!eicg.b(ccbvVar.u())) {
                    throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
                }
                eieuVarH = eiiy.h("JoinedGroupProcessor.process");
                try {
                    if (cbwdVar.c != 2) {
                        throw new IllegalArgumentException("MlsContext is missing the incoming request.");
                    }
                    if (epunVar.c != 3) {
                        throw new IllegalArgumentException("Result is not joined group result.");
                    }
                    strE = ((epte) epunVar.d).b.E();
                    aufh aufhVar = cbwdVar.c == 2 ? (aufh) cbwdVar.d : aufh.b;
                    aufhVar.getClass();
                    cbzh cbzhVar = this.a;
                    ccep ccepVar = new ccep(strE);
                    ccbvVar.d = cbwdVar;
                    ccbvVar.f = eieuVarH;
                    ccbvVar.e = strE;
                    ccbvVar.c = 1;
                    awso awsoVar = aufhVar.g;
                    if (awsoVar == null) {
                        awsoVar = awso.a;
                    }
                    awsoVar.getClass();
                    String str2 = awsoVar.b;
                    str2.getClass();
                    objB = !fdgn.H(str2) ? cbzhVar.b(aufhVar, ccepVar, awsoVar, ccbvVar) : cbzhVar.a(aufhVar, ccepVar, ccbvVar);
                    if (objB != fcylVar) {
                    }
                    return fcylVar;
                } catch (Throwable th) {
                    th = th;
                    epunVar = eieuVarH;
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        fczl.a(epunVar, th);
                        throw th2;
                    }
                }
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = ccbvVar.e;
                eieuVar = ccbvVar.f;
                cbwdVar2 = ccbvVar.d;
                fctl.b(obj);
                ccpl ccplVar = (ccpl) obj;
                cbqj cbqjVar = this.c;
                conversationIdTypeA = cbqjVar.a(new cbqx(str));
                if (conversationIdTypeA != null) {
                    throw new IllegalStateException(a.v(str, "Failed to find conversation for MLS group "));
                }
                cbqjVar.i(conversationIdTypeA, ccplVar);
                str.getClass();
                ccai ccaiVar = new ccai(cbwdVar2, new ccep(str));
                fczl.a(eieuVar, null);
                return ccaiVar;
            }
            String str3 = ccbvVar.e;
            eieu eieuVar2 = ccbvVar.f;
            cbwd cbwdVar3 = ccbvVar.d;
            fctl.b(obj);
            strE = str3;
            cbwdVar = cbwdVar3;
            objB = obj;
            eieuVarH = eieuVar2;
            ((Boolean) objB).booleanValue();
            ccpm ccpmVar = this.b;
            aubq aubqVar = (cbwdVar.c == 2 ? (aufh) cbwdVar.d : aufh.b).h;
            if (aubqVar == null) {
                aubqVar = aubq.a;
            }
            aubqVar.getClass();
            ccbvVar.d = cbwdVar;
            ccbvVar.f = eieuVarH;
            ccbvVar.e = strE;
            ccbvVar.c = 2;
            Object objC = ccpmVar.c(aubqVar);
            if (objC != fcylVar) {
                cbwdVar2 = cbwdVar;
                str = strE;
                eieuVar = eieuVarH;
                obj = objC;
                ccpl ccplVar2 = (ccpl) obj;
                cbqj cbqjVar2 = this.c;
                conversationIdTypeA = cbqjVar2.a(new cbqx(str));
                if (conversationIdTypeA != null) {
                }
            }
            return fcylVar;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ccbo
    public final /* synthetic */ boolean b() {
        return false;
    }
}
