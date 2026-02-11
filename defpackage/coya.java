package defpackage;

import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class coya implements atnv {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0096  */
    @Override // defpackage.atnv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final emxe a(atbq atbqVar) {
        atbd atbdVar = (atbd) atbqVar;
        coid coidVar = atbdVar.a;
        coidVar.getClass();
        Optional optional = atbdVar.e;
        optional.getClass();
        Throwable th = (Throwable) fdct.b(optional);
        int i = 5;
        switch (coidVar) {
            case FILE_TRANSFER_FAILURE_REASON_UNKNOWN:
            case FILE_TRANSFER_FAILURE_REASON_EMPTY_HTTP_RESPONSE_BODY:
            case FILE_TRANSFER_FAILURE_REASON_WRITING_TO_FILE_FAILED:
            case FILE_TRANSFER_FAILURE_REASON_MESSAGE_NOT_FOUND:
            case FILE_TRANSFER_FAILURE_REASON_INVALID_MESSAGE:
            case FILE_TRANSFER_FAILURE_REASON_MANUAL_CANCELLATION:
            case FILE_TRANSFER_FAILURE_REASON_UNEXPECTED_CANCELLATION:
            case FILE_TRANSFER_FAILURE_REASON_MAX_REDIRECTS_REACHED:
            case FILE_TRANSFER_FAILURE_REASON_CLOSING_THE_FILE_FAILED:
            case FILE_TRANSFER_FAILURE_REASON_OPENING_THE_FILE_FAILED:
            case FILE_TRANSFER_FAILURE_REASON_FAILED_TO_PARSE_XML:
            case FILE_TRANSFER_FAILURE_REASON_INVALID_RCS_CONFIGURATION:
            case FILE_TRANSFER_FAILURE_REASON_FAILED_TO_READ_HTTP_RESPONSE:
            case FILE_TRANSFER_FAILURE_REASON_FAILED_TO_PREPARE_FILE:
            case FILE_TRANSFER_FAILURE_REASON_FAILED_TO_GET_ACTIVE_TRANSPORT:
            case FILE_TRANSFER_FAILURE_REASON_FAILED_TO_GET_FILE_SIZE:
            case FILE_TRANSFER_FAILURE_REASON_FAILED_TO_READ_THUMBNAIL_INFO_IN_DB:
            case FILE_TRANSFER_FAILURE_REASON_MISSING_THUMBNAIL:
            case FILE_TRANSFER_FAILURE_REASON_FILE_NOT_FOUND_WHILE_TRYING_TO_DECRYPT:
            case FILE_TRANSFER_FAILURE_REASON_FAILED_TO_INSERT_OR_UPDATE_FILE_TRANSFER_ENTRY_IN_DB:
                i = 2;
                emxb emxbVar = (emxb) emxe.a.createBuilder();
                emxbVar.copyOnWrite();
                emxe emxeVar = (emxe) emxbVar.instance;
                emxeVar.c = i - 1;
                emxeVar.b |= 1;
                evsn evsnVarBuild = emxbVar.build();
                evsnVarBuild.getClass();
                return (emxe) evsnVarBuild;
            case FILE_TRANSFER_FAILURE_REASON_HTTP_REQUEST_FAILED:
                int i2 = atbdVar.b;
                if ((i2 >= 500 && i2 < 600) || i2 == 408) {
                    i = 3;
                } else if (i2 != 401) {
                }
                emxb emxbVar2 = (emxb) emxe.a.createBuilder();
                emxbVar2.copyOnWrite();
                emxe emxeVar2 = (emxe) emxbVar2.instance;
                emxeVar2.c = i - 1;
                emxeVar2.b |= 1;
                evsn evsnVarBuild2 = emxbVar2.build();
                evsnVarBuild2.getClass();
                return (emxe) evsnVarBuild2;
            case FILE_TRANSFER_FAILURE_REASON_TACHYON_TOKEN_FAILURE:
                if (th == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                if (!(th instanceof eqco)) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                eqcs eqcsVar = eqcs.a;
                eqcs eqcsVar2 = ((eqco) th).a;
                if (eqcq.a(eqcsVar2)) {
                    eqcr eqcrVar = eqcsVar2.c;
                    switch (eqcrVar.ordinal()) {
                        case 0:
                        case 4:
                        case 5:
                        case 6:
                            break;
                        case 1:
                            break;
                        case 2:
                            break;
                        case 3:
                            i = 4;
                            break;
                        default:
                            throw new IllegalArgumentException("unknown enum value: ".concat(eqcrVar.toString()));
                    }
                }
                emxb emxbVar22 = (emxb) emxe.a.createBuilder();
                emxbVar22.copyOnWrite();
                emxe emxeVar22 = (emxe) emxbVar22.instance;
                emxeVar22.c = i - 1;
                emxeVar22.b |= 1;
                evsn evsnVarBuild22 = emxbVar22.build();
                evsnVarBuild22.getClass();
                return (emxe) evsnVarBuild22;
            case FILE_TRANSFER_FAILURE_REASON_TRANSFER_EXCEPTION:
                if (th == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                if (!(th instanceof eycx)) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                eycx eycxVar = (eycx) th;
                if (eycxVar.a == eycw.BAD_URL || eycxVar.a()) {
                }
                emxb emxbVar222 = (emxb) emxe.a.createBuilder();
                emxbVar222.copyOnWrite();
                emxe emxeVar222 = (emxe) emxbVar222.instance;
                emxeVar222.c = i - 1;
                emxeVar222.b |= 1;
                evsn evsnVarBuild222 = emxbVar222.build();
                evsnVarBuild222.getClass();
                return (emxe) evsnVarBuild222;
            default:
                throw new fctg();
        }
    }
}
