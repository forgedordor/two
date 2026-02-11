package defpackage;

import com.google.communication.synapse.security.scytale.ReceiptError;
import com.google.communication.synapse.security.scytale.ReceiptInfo;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bwjh {
    private static final cqce a = cqce.g("BugleE2eeEtouffee", "ReceiptInfos");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ReceiptInfo a(evqs evqsVar) {
        return b((eyfv) evsn.parseFrom(eyfv.a, evqsVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static ReceiptInfo b(eyfv eyfvVar) {
        ReceiptError receiptError;
        String str = eyfvVar.c;
        eyfu eyfuVarB = eyfu.b(eyfvVar.d);
        if (eyfuVarB == null) {
            eyfuVarB = eyfu.UNKNOWN;
        }
        int iOrdinal = eyfuVarB.ordinal();
        if (iOrdinal == 0) {
            receiptError = ReceiptError.UNKNOWN;
        } else if (iOrdinal == 1) {
            receiptError = ReceiptError.SUCCESS;
        } else if (iOrdinal == 2) {
            receiptError = ReceiptError.FAILED_TO_DECRYPT;
        } else if (iOrdinal == 3) {
            receiptError = ReceiptError.OTK_NOT_TARGETED_TO_ME;
        } else if (iOrdinal != 4) {
            cqbd cqbdVarE = a.e();
            cqbdVarE.I("Unknown ReceiptInfo.Error value");
            cqbdVarE.y("error", eyfuVarB.f);
            cqbdVarE.r();
            receiptError = ReceiptError.UNKNOWN;
        }
        return new ReceiptInfo(str, 0L, receiptError, eyfvVar.e.I());
    }
}
