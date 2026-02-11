package defpackage;

import android.telephony.SmsMessage;
import j$.time.Instant;
import java.util.List;
import java.util.UUID;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class chjc {
    private static final ekrg b = ekrg.c("com/google/android/apps/messaging/shared/pipeline/sms/receive/SmsReceivePipelineAdapter");
    public final fdjx a;
    private final cgxw c;
    private final fcsu d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public chjc(cgxw cgxwVar, fdjx fdjxVar, fcsu fcsuVar) {
        cgxwVar.getClass();
        fdjxVar.getClass();
        fcsuVar.getClass();
        this.c = cgxwVar;
        this.a = fdjxVar;
        this.d = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:65:? */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ef A[PHI: r14
      0x00ef: PHI (r14v9 int) = (r14v1 int), (r14v1 int), (r14v4 int), (r14v5 int) binds: [B:35:0x00ed, B:40:0x0111, B:44:0x0117, B:47:0x0130] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x016a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(int i, long j, fhaz fhazVar, List list, fcxy fcxyVar) throws Throwable {
        chja chjaVar;
        ekvt ekvtVarA;
        int i2;
        Instant instant;
        String str;
        String str2;
        boolean z;
        int i3;
        String str3;
        String str4;
        String str5;
        int i4;
        int i5;
        ?? r2;
        Throwable th;
        if (fcxyVar instanceof chja) {
            chjaVar = (chja) fcxyVar;
            int i6 = chjaVar.d;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                chjaVar.d = i6 - Integer.MIN_VALUE;
            } else {
                chjaVar = new chja(this, fcxyVar);
            }
        }
        chja chjaVar2 = chjaVar;
        Object objE = chjaVar2.b;
        fcyl fcylVar = fcyl.a;
        int i7 = chjaVar2.d;
        if (i7 == 0) {
            fctl.b(objE);
            ekvr ekvrVarA = ekvw.a();
            ekvrVarA.b(cqnc.d, new Long(j));
            ekvtVarA = ekvrVarA.a();
            try {
                ((ekrd) b.h().h("com/google/android/apps/messaging/shared/pipeline/sms/receive/SmsReceivePipelineAdapter", "receiveSms", 53, "SmsReceivePipelineAdapter.kt")).q("Received SMS for processing in pipeline.");
                if (list.isEmpty()) {
                    throw new IllegalStateException("Received empty list of messages. SubId: " + i + ", xMessageId: " + j);
                }
                SmsMessage smsMessage = (SmsMessage) list.get(0);
                UUID uuidRandomUUID = UUID.randomUUID();
                uuidRandomUUID.getClass();
                String pseudoSubject = smsMessage.getPseudoSubject();
                pseudoSubject.getClass();
                boolean zIsReplyPathPresent = smsMessage.isReplyPathPresent();
                String serviceCenterAddress = smsMessage.getServiceCenterAddress();
                String str6 = serviceCenterAddress == null ? "" : serviceCenterAddress;
                int protocolIdentifier = smsMessage.getProtocolIdentifier();
                String originatingAddress = smsMessage.getOriginatingAddress();
                String str7 = originatingAddress == null ? "" : originatingAddress;
                String displayOriginatingAddress = smsMessage.getDisplayOriginatingAddress();
                String str8 = displayOriginatingAddress == null ? "" : displayOriginatingAddress;
                String str9 = str6;
                boolean zIsEmail = smsMessage.isEmail();
                String strAF = fcva.aF(list, "", null, null, new fdap() { // from class: chiy
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj) {
                        String str10 = "";
                        SmsMessage smsMessage2 = (SmsMessage) obj;
                        smsMessage2.getClass();
                        try {
                            String displayMessageBody = smsMessage2.getDisplayMessageBody();
                            if (displayMessageBody != null) {
                                str10 = displayMessageBody;
                            }
                        } catch (NullPointerException unused) {
                        }
                        return fdgn.q(str10, "\f", "\r");
                    }
                }, 30);
                Instant instantOfEpochMilli = Instant.ofEpochMilli(smsMessage.getTimestampMillis());
                instantOfEpochMilli.getClass();
                SmsMessage.MessageClass messageClass = smsMessage.getMessageClass();
                messageClass.getClass();
                int i8 = 2;
                if (!((cqjy) this.d.b()).g && (i2 = chiz.a[messageClass.ordinal()]) != 1) {
                    if (i2 != 2) {
                        i8 = 4;
                        if (i2 == 3) {
                            String str10 = str7;
                            instant = instantOfEpochMilli;
                            str = pseudoSubject;
                            str2 = str10;
                            String str11 = str8;
                            i4 = i8;
                            z = zIsReplyPathPresent;
                            str3 = str11;
                            i5 = i;
                            i3 = protocolIdentifier;
                            str4 = str9;
                            str5 = strAF;
                            chij chijVar = new chij(j, uuidRandomUUID, fhazVar, new chic(str, i5, z, str4, i3, str2, str3, zIsEmail, str5, instant, i4));
                            cgxw cgxwVar = this.c;
                            cgxy cgxyVar = cgxy.b;
                            chjaVar2.a = ekvtVarA;
                            chjaVar2.d = 1;
                            objE = cgxwVar.e(cgxyVar, chijVar, chjaVar2);
                            if (objE != fcylVar) {
                                return fcylVar;
                            }
                            r2 = ekvtVarA;
                        } else if (i2 != 4) {
                            String str12 = str7;
                            instant = instantOfEpochMilli;
                            str = pseudoSubject;
                            str2 = str12;
                            i5 = i;
                            z = zIsReplyPathPresent;
                            i3 = protocolIdentifier;
                            str3 = str8;
                            str4 = str9;
                            i4 = 1;
                            str5 = strAF;
                            chij chijVar2 = new chij(j, uuidRandomUUID, fhazVar, new chic(str, i5, z, str4, i3, str2, str3, zIsEmail, str5, instant, i4));
                            cgxw cgxwVar2 = this.c;
                            cgxy cgxyVar2 = cgxy.b;
                            chjaVar2.a = ekvtVarA;
                            chjaVar2.d = 1;
                            objE = cgxwVar2.e(cgxyVar2, chijVar2, chjaVar2);
                            if (objE != fcylVar) {
                            }
                        } else {
                            i8 = 5;
                            String str102 = str7;
                            instant = instantOfEpochMilli;
                            str = pseudoSubject;
                            str2 = str102;
                            String str112 = str8;
                            i4 = i8;
                            z = zIsReplyPathPresent;
                            str3 = str112;
                            i5 = i;
                            i3 = protocolIdentifier;
                            str4 = str9;
                            str5 = strAF;
                            chij chijVar22 = new chij(j, uuidRandomUUID, fhazVar, new chic(str, i5, z, str4, i3, str2, str3, zIsEmail, str5, instant, i4));
                            cgxw cgxwVar22 = this.c;
                            cgxy cgxyVar22 = cgxy.b;
                            chjaVar2.a = ekvtVarA;
                            chjaVar2.d = 1;
                            objE = cgxwVar22.e(cgxyVar22, chijVar22, chjaVar2);
                            if (objE != fcylVar) {
                            }
                        }
                    } else {
                        String str13 = str7;
                        instant = instantOfEpochMilli;
                        str = pseudoSubject;
                        str2 = str13;
                        z = zIsReplyPathPresent;
                        i3 = protocolIdentifier;
                        str3 = str8;
                        str4 = str9;
                        str5 = strAF;
                        i4 = 3;
                        i5 = i;
                        chij chijVar222 = new chij(j, uuidRandomUUID, fhazVar, new chic(str, i5, z, str4, i3, str2, str3, zIsEmail, str5, instant, i4));
                        cgxw cgxwVar222 = this.c;
                        cgxy cgxyVar222 = cgxy.b;
                        chjaVar2.a = ekvtVarA;
                        chjaVar2.d = 1;
                        objE = cgxwVar222.e(cgxyVar222, chijVar222, chjaVar2);
                        if (objE != fcylVar) {
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                th = th;
                throw th;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r2 = chjaVar2.a;
            try {
                fctl.b(objE);
                r2 = r2;
            } catch (Throwable th3) {
                th = th3;
                ekvtVarA = r2;
                th = th;
                try {
                    throw th;
                } catch (Throwable th4) {
                    fczl.a(ekvtVarA, th);
                    throw th4;
                }
            }
        }
        fczl.a(r2, null);
        return fctx.a;
    }
}
