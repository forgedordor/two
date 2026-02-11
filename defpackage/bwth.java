package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.ims.rcsservice.businessinfo.BasePaymentResult;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bwth {
    private final fcsu a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bwth(fcsu fcsuVar) {
        fcsuVar.getClass();
        this.a = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0039 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final bwtg a(MessageCoreData messageCoreData) {
        int iK = messageCoreData.k();
        if (iK != 211) {
            if (iK == 252) {
                return apvh.a() ? new bwte(messageCoreData) : new bwsd(messageCoreData);
            }
            if (iK != 233 && iK != 234) {
                switch (iK) {
                    case BasePaymentResult.ERROR_REQUEST_FAILED /* 200 */:
                        return ((baxe) this.a.b()).l(messageCoreData.A(), messageCoreData.o()) == null ? new bwso(messageCoreData) : new bwse(messageCoreData);
                    case BasePaymentResult.ERROR_REQUEST_TIMEOUT /* 201 */:
                    case BasePaymentResult.ERROR_REQUEST_CONNECTION_FAILED /* 202 */:
                        return new bwse(messageCoreData);
                    case BasePaymentResult.ERROR_BOT_DOMAIN_NOT_WHITELISTED /* 203 */:
                        return new bwso(messageCoreData);
                    default:
                        switch (iK) {
                            case 215:
                            case 216:
                            case 219:
                                break;
                            case 217:
                            case 218:
                                break;
                            default:
                                switch (iK) {
                                    case 225:
                                        break;
                                    case 226:
                                    case 229:
                                        break;
                                    case 227:
                                    case 228:
                                    case 230:
                                    case 231:
                                        break;
                                    default:
                                        return bwti.a(messageCoreData.k()) ? new bwsd(messageCoreData) : new bwsp(messageCoreData);
                                }
                            case 220:
                            case 221:
                                break;
                        }
                }
            }
            return new bwte(messageCoreData);
        }
        return new bwsl(messageCoreData);
    }
}
