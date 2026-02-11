package defpackage;

import com.google.android.ims.rcsservice.businessinfo.BasePaymentResult;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dvjj {
    private static dvjj a;
    private final Set b = new HashSet();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private dvjj() {
        dvjm.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static synchronized dvjj c() {
        if (a == null) {
            a = new dvjj();
        }
        return a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @SafeVarargs
    private static ejwi d(Object... objArr) {
        return ejwi.j(ekgb.p(objArr));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v12, resolved type: java.util.Set */
    /* JADX DEBUG: Multi-variable search result rejected for r6v2, resolved type: E */
    /* JADX WARN: Failed to find 'out' block for switch in B:37:0x0170. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0122 A[FALL_THROUGH] */
    /* JADX WARN: Type inference failed for: r14v19, types: [java.lang.Object, java.util.Collection] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized List a() {
        ekfw ekfwVar;
        boolean zV;
        boolean z;
        ejwi ejwiVarD;
        ejwi ejwiVarD2;
        ejwi ejwiVarD3;
        int i = 209;
        ekgb ekgbVarC = ekgb.C(208, 199, 2003, 204, 2002, 2000, 213, 209, 205, 195, Integer.valueOf(BasePaymentResult.ERROR_REQUEST_FAILED), 210, 2001, 196, Integer.valueOf(BasePaymentResult.ERROR_BOT_DOMAIN_NOT_WHITELISTED), 212, 206, 194, Integer.valueOf(BasePaymentResult.ERROR_REQUEST_TIMEOUT), 198, 211, 192, Integer.valueOf(BasePaymentResult.ERROR_REQUEST_CONNECTION_FAILED), 197, 193, 207);
        ekfwVar = new ekfw();
        int i2 = ((ekoe) ekgbVarC).c;
        int i3 = 0;
        while (i3 < i2) {
            Integer num = (Integer) ekgbVarC.get(i3);
            int iIntValue = num.intValue();
            if (iIntValue == 198) {
                zV = fbfm.a.get().v();
            } else if (iIntValue == 208) {
                if (fbfm.a.get().y() && !ejwk.c(dvhp.a().b(1))) {
                    zV = true;
                }
                zV = false;
            } else if (iIntValue != i) {
                switch (iIntValue) {
                    case 211:
                        zV = fbfm.o();
                        break;
                    case 212:
                        zV = fbfm.n();
                        break;
                    default:
                        switch (iIntValue) {
                            case 2001:
                            case 2003:
                                break;
                            case 2002:
                                zV = fbeu.a.get().a();
                                break;
                            default:
                                zV = true;
                                break;
                        }
                    case 213:
                        zV = false;
                        break;
                }
            }
            int iIntValue2 = num.intValue();
            if (iIntValue2 == 211) {
                zV = fbfm.o();
            } else if (iIntValue2 == 2001 || iIntValue2 == 2003) {
                zV = false;
            }
            int iIntValue3 = num.intValue();
            switch (iIntValue3) {
                case 192:
                    z = false;
                    ejwiVarD = d(new Integer[0]);
                    break;
                case 193:
                    z = false;
                    ejwiVarD = d(new Integer[0]);
                    break;
                case 194:
                    z = false;
                    ejwiVarD = d(new Integer[0]);
                    break;
                case 195:
                    ejwiVarD = d(1);
                    z = false;
                    break;
                case 196:
                    ejwiVarD2 = d(2);
                    ejwiVarD = ejwiVarD2;
                    z = false;
                    break;
                case 197:
                    ejwiVarD2 = d(new Integer[0]);
                    ejwiVarD = ejwiVarD2;
                    z = false;
                    break;
                case 198:
                    ejwiVarD2 = d(2);
                    ejwiVarD = ejwiVarD2;
                    z = false;
                    break;
                case 199:
                    ejwiVarD2 = d(new Integer[0]);
                    ejwiVarD = ejwiVarD2;
                    z = false;
                    break;
                case BasePaymentResult.ERROR_REQUEST_FAILED /* 200 */:
                    ejwiVarD2 = d(1);
                    ejwiVarD = ejwiVarD2;
                    z = false;
                    break;
                case BasePaymentResult.ERROR_REQUEST_TIMEOUT /* 201 */:
                    ejwiVarD2 = d(new Integer[0]);
                    ejwiVarD = ejwiVarD2;
                    z = false;
                    break;
                case BasePaymentResult.ERROR_REQUEST_CONNECTION_FAILED /* 202 */:
                    z = false;
                    ejwiVarD3 = d(new Integer[0]);
                    ejwiVarD = ejwiVarD3;
                    break;
                case BasePaymentResult.ERROR_BOT_DOMAIN_NOT_WHITELISTED /* 203 */:
                    ejwiVarD2 = d(2);
                    ejwiVarD = ejwiVarD2;
                    z = false;
                    break;
                case 204:
                    ejwiVarD2 = d(new Integer[0]);
                    ejwiVarD = ejwiVarD2;
                    z = false;
                    break;
                case 205:
                    z = false;
                    ejwiVarD3 = d(new Integer[0]);
                    ejwiVarD = ejwiVarD3;
                    break;
                case 206:
                    z = false;
                    ejwiVarD3 = d(new Integer[0]);
                    ejwiVarD = ejwiVarD3;
                    break;
                case 207:
                    z = false;
                    ejwiVarD3 = d(new Integer[0]);
                    ejwiVarD = ejwiVarD3;
                    break;
                case 208:
                    z = false;
                    ejwiVarD3 = d(new Integer[0]);
                    ejwiVarD = ejwiVarD3;
                    break;
                case 209:
                    z = false;
                    ejwiVarD3 = d(new Integer[0]);
                    ejwiVarD = ejwiVarD3;
                    break;
                case 210:
                    z = false;
                    ejwiVarD3 = d(new Integer[0]);
                    ejwiVarD = ejwiVarD3;
                    break;
                case 211:
                    ejwiVarD2 = d(2);
                    ejwiVarD = ejwiVarD2;
                    z = false;
                    break;
                case 212:
                    ejwiVarD2 = d(2);
                    ejwiVarD = ejwiVarD2;
                    z = false;
                    break;
                case 213:
                    ejwiVarD2 = d(new Integer[0]);
                    ejwiVarD = ejwiVarD2;
                    z = false;
                    break;
                default:
                    switch (iIntValue3) {
                        case 2000:
                            z = false;
                            ejwiVarD3 = d(new Integer[0]);
                            ejwiVarD = ejwiVarD3;
                            break;
                        case 2001:
                            z = false;
                            ejwiVarD3 = d(new Integer[0]);
                            ejwiVarD = ejwiVarD3;
                            break;
                        case 2002:
                            z = false;
                            ejwiVarD3 = d(new Integer[0]);
                            ejwiVarD = ejwiVarD3;
                            break;
                        case 2003:
                            z = false;
                            ejwiVarD3 = d(new Integer[0]);
                            ejwiVarD = ejwiVarD3;
                            break;
                        default:
                            ejwiVarD2 = ejud.a;
                            ejwiVarD = ejwiVarD2;
                            z = false;
                            break;
                    }
                    break;
            }
            boolean zContainsAll = ejwiVarD.g() ? this.b.containsAll(ejwiVarD.c()) : z;
            if (zV && zContainsAll) {
                ekfwVar.h(num);
            }
            i3++;
            i = 209;
        }
        return ekfwVar.g();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized void b(ekgb ekgbVar) {
        this.b.addAll(ekgbVar);
    }
}
