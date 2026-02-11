package defpackage;

import androidx.car.app.navigation.model.Maneuver;
import io.grpc.Status;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eqfj {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final eqcs a(Status status, fbrg fbrgVar) {
        ezqf ezqfVar;
        felx felxVarB;
        eqcp eqcpVar;
        eqcr eqcrVar;
        eqcr eqcrVar2 = null;
        if (fbrgVar != null) {
            eqfi eqfiVar = new eqfi();
            int i = fbrb.d;
            ezqfVar = (ezqf) fbrgVar.c(new fbqy("google.internal.communications.instantmessaging.v1.tachyonerror-bin", eqfiVar));
        } else {
            ezqfVar = null;
        }
        if (ezqfVar == null) {
            felxVarB = felx.UNKNOWN;
        } else {
            felxVarB = felx.b(ezqfVar.b);
            if (felxVarB == null) {
                felxVarB = felx.UNRECOGNIZED;
            }
            if (felxVarB == null) {
            }
        }
        Status.Code code = status.getCode();
        switch (code.ordinal()) {
            case 1:
                eqcpVar = eqcp.a;
                break;
            case 2:
                eqcpVar = eqcp.b;
                break;
            case 3:
                eqcpVar = eqcp.c;
                break;
            case 4:
                eqcpVar = eqcp.d;
                break;
            case 5:
                eqcpVar = eqcp.e;
                break;
            case 6:
                eqcpVar = eqcp.f;
                break;
            case 7:
                eqcpVar = eqcp.g;
                break;
            case 8:
                eqcpVar = eqcp.h;
                break;
            case 9:
                eqcpVar = eqcp.i;
                break;
            case 10:
                eqcpVar = eqcp.j;
                break;
            case 11:
                eqcpVar = eqcp.k;
                break;
            case 12:
                eqcpVar = eqcp.l;
                break;
            case 13:
                eqcpVar = eqcp.m;
                break;
            case 14:
                eqcpVar = eqcp.n;
                break;
            case 15:
                eqcpVar = eqcp.o;
                break;
            case 16:
                eqcpVar = eqcp.p;
                break;
            default:
                throw new IllegalArgumentException("unknown enum value: ".concat(code.toString()));
        }
        eqcpVar.getClass();
        Status.Code code2 = status.getCode();
        switch (felxVarB.ordinal()) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 6:
            case 7:
            case 8:
            case 9:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 32:
            case 37:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
                eqcrVar = null;
                break;
            case 4:
            case 5:
            case 10:
            case 38:
                eqcrVar = eqcr.c;
                break;
            case 31:
            case 33:
                eqcrVar = eqcr.d;
                break;
            case 34:
                eqcrVar = eqcr.e;
                break;
            case 35:
                eqcrVar = eqcr.f;
                break;
            case 36:
                eqcrVar = eqcr.a;
                break;
            case Maneuver.TYPE_DESTINATION /* 39 */:
                eqcrVar = eqcr.g;
                break;
            default:
                throw new fctg();
        }
        if (eqcrVar == null) {
            switch (code2) {
                case CANCELLED:
                case UNKNOWN:
                case DEADLINE_EXCEEDED:
                case RESOURCE_EXHAUSTED:
                case ABORTED:
                case INTERNAL:
                case UNAVAILABLE:
                    eqcrVar2 = eqcr.b;
                case OK:
                case INVALID_ARGUMENT:
                case NOT_FOUND:
                case ALREADY_EXISTS:
                case PERMISSION_DENIED:
                case FAILED_PRECONDITION:
                case OUT_OF_RANGE:
                case UNIMPLEMENTED:
                case DATA_LOSS:
                case UNAUTHENTICATED:
                    if (eqcrVar2 != null) {
                        eqcrVar = eqcrVar2;
                        break;
                    } else {
                        eqcrVar = eqcr.a;
                        break;
                    }
                default:
                    throw new fctg();
            }
        }
        return new eqcs(eqcpVar, eqcrVar);
    }
}
