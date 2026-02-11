package defpackage;

import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import java.util.function.Consumer;
import java.util.function.Function;
import org.chromium.net.CronetException;

/* compiled from: PG */
/* loaded from: classes6.dex */
public abstract class atbq {
    public static final eksp f = eksp.c("BugleFileTransfer");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static atbp g() {
        atbc atbcVar = new atbc();
        atbcVar.f(coid.FILE_TRANSFER_FAILURE_REASON_UNKNOWN);
        atbcVar.e(0);
        atbcVar.d(ekoj.a);
        atbcVar.g("");
        return atbcVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final emwt l() {
        int i;
        emwt emwtVar = (emwt) emwy.a.createBuilder();
        coid coidVarB = b();
        switch (coidVarB) {
            case FILE_TRANSFER_FAILURE_REASON_UNKNOWN:
                i = 1;
                break;
            case FILE_TRANSFER_FAILURE_REASON_HTTP_REQUEST_FAILED:
                i = 2;
                break;
            case FILE_TRANSFER_FAILURE_REASON_EMPTY_HTTP_RESPONSE_BODY:
                i = 3;
                break;
            case FILE_TRANSFER_FAILURE_REASON_WRITING_TO_FILE_FAILED:
                i = 4;
                break;
            case FILE_TRANSFER_FAILURE_REASON_MESSAGE_NOT_FOUND:
                i = 5;
                break;
            case FILE_TRANSFER_FAILURE_REASON_INVALID_MESSAGE:
                i = 6;
                break;
            case FILE_TRANSFER_FAILURE_REASON_MANUAL_CANCELLATION:
            default:
                throw new IllegalArgumentException("unknown enum value: ".concat(String.valueOf(String.valueOf(coidVarB))));
            case FILE_TRANSFER_FAILURE_REASON_UNEXPECTED_CANCELLATION:
                i = 7;
                break;
            case FILE_TRANSFER_FAILURE_REASON_MAX_REDIRECTS_REACHED:
                i = 8;
                break;
            case FILE_TRANSFER_FAILURE_REASON_CLOSING_THE_FILE_FAILED:
                i = 9;
                break;
            case FILE_TRANSFER_FAILURE_REASON_OPENING_THE_FILE_FAILED:
                i = 10;
                break;
            case FILE_TRANSFER_FAILURE_REASON_FAILED_TO_PARSE_XML:
                i = 11;
                break;
            case FILE_TRANSFER_FAILURE_REASON_TACHYON_TOKEN_FAILURE:
                i = 12;
                break;
            case FILE_TRANSFER_FAILURE_REASON_INVALID_RCS_CONFIGURATION:
                i = 13;
                break;
            case FILE_TRANSFER_FAILURE_REASON_FAILED_TO_READ_HTTP_RESPONSE:
                i = 14;
                break;
            case FILE_TRANSFER_FAILURE_REASON_TRANSFER_EXCEPTION:
                i = 15;
                break;
            case FILE_TRANSFER_FAILURE_REASON_FAILED_TO_PREPARE_FILE:
                i = 16;
                break;
            case FILE_TRANSFER_FAILURE_REASON_FAILED_TO_GET_ACTIVE_TRANSPORT:
                i = 17;
                break;
            case FILE_TRANSFER_FAILURE_REASON_FAILED_TO_GET_FILE_SIZE:
                i = 18;
                break;
            case FILE_TRANSFER_FAILURE_REASON_FAILED_TO_READ_THUMBNAIL_INFO_IN_DB:
                i = 19;
                break;
            case FILE_TRANSFER_FAILURE_REASON_MISSING_THUMBNAIL:
                i = 20;
                break;
            case FILE_TRANSFER_FAILURE_REASON_FILE_NOT_FOUND_WHILE_TRYING_TO_DECRYPT:
                i = 21;
                break;
            case FILE_TRANSFER_FAILURE_REASON_FAILED_TO_INSERT_OR_UPDATE_FILE_TRANSFER_ENTRY_IN_DB:
                i = 22;
                break;
        }
        emwtVar.copyOnWrite();
        emwy emwyVar = (emwy) emwtVar.instance;
        emwyVar.e = i - 1;
        emwyVar.b |= 1;
        emwz emwzVar = (emwz) emxa.a.createBuilder();
        long jA = a();
        emwzVar.copyOnWrite();
        emxa emxaVar = (emxa) emwzVar.instance;
        emxaVar.b = 1 | emxaVar.b;
        emxaVar.c = jA;
        emwtVar.copyOnWrite();
        emwy emwyVar2 = (emwy) emwtVar.instance;
        emxa emxaVar2 = (emxa) emwzVar.build();
        emxaVar2.getClass();
        emwyVar2.f = emxaVar2;
        emwyVar2.b |= 2;
        return emwtVar;
    }

    public abstract int a();

    public abstract coid b();

    public abstract ekgp c();

    public abstract Optional d();

    public abstract Optional e();

    public abstract String f();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final emwy h() {
        final emwt emwtVarL = l();
        d().ifPresent(new Consumer() { // from class: atbo
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                eksp ekspVar = atbq.f;
                enof enofVarA = comy.a((CronetException) obj);
                emwt emwtVar = emwtVarL;
                emwtVar.copyOnWrite();
                emwy emwyVar = (emwy) emwtVar.instance;
                emwy emwyVar2 = emwy.a;
                enofVarA.getClass();
                emwyVar.g = enofVarA;
                emwyVar.b |= 4;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        return (emwy) emwtVarL.build();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final emwy i(emxe emxeVar) {
        final emwt emwtVarL = l();
        emwtVarL.copyOnWrite();
        emwy emwyVar = (emwy) emwtVarL.instance;
        emwy emwyVar2 = emwy.a;
        emxeVar.getClass();
        emwyVar.h = emxeVar;
        emwyVar.b |= 8;
        d().ifPresent(new Consumer() { // from class: atbk
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                eksp ekspVar = atbq.f;
                enof enofVarA = comy.a((CronetException) obj);
                emwt emwtVar = emwtVarL;
                emwtVar.copyOnWrite();
                emwy emwyVar3 = (emwy) emwtVar.instance;
                emwy emwyVar4 = emwy.a;
                enofVarA.getClass();
                emwyVar3.g = enofVarA;
                emwyVar3.b |= 4;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        return (emwy) emwtVarL.build();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0080 A[PHI: r2
      0x0080: PHI (r2v2 int) = (r2v1 int), (r2v3 int) binds: [B:8:0x005a, B:14:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final emwy j(int i, emxe emxeVar) {
        final emwt emwtVarL = l();
        emwtVarL.copyOnWrite();
        emwy emwyVar = (emwy) emwtVarL.instance;
        emwy emwyVar2 = emwy.a;
        emxeVar.getClass();
        emwyVar.h = emxeVar;
        emwyVar.b |= 8;
        emwtVarL.copyOnWrite();
        emwy emwyVar3 = (emwy) emwtVarL.instance;
        emwyVar3.b |= 16;
        emwyVar3.i = i;
        d().ifPresent(new Consumer() { // from class: atbn
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                eksp ekspVar = atbq.f;
                enof enofVarA = comy.a((CronetException) obj);
                emwt emwtVar = emwtVarL;
                emwtVar.copyOnWrite();
                emwy emwyVar4 = (emwy) emwtVar.instance;
                emwy emwyVar5 = emwy.a;
                enofVarA.getClass();
                emwyVar4.g = enofVarA;
                emwyVar4.b |= 4;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        int iOrdinal = b().ordinal();
        int i2 = 6;
        if (iOrdinal == 12) {
            exzm exzmVarA = eqcw.a(((eqco) e().get()).a);
            emwtVarL.copyOnWrite();
            emwy emwyVar4 = (emwy) emwtVarL.instance;
            emwyVar4.d = exzmVarA;
            emwyVar4.c = 6;
        } else if (iOrdinal == 15) {
            eycw eycwVar = ((eycx) e().get()).a;
            eycwVar.getClass();
            int iOrdinal2 = eycwVar.ordinal();
            int i3 = 2;
            if (iOrdinal2 == 0) {
                i2 = i3;
                emwtVarL.copyOnWrite();
                emwy emwyVar5 = (emwy) emwtVarL.instance;
                emwyVar5.d = Integer.valueOf(i2 - 1);
                emwyVar5.c = 7;
            } else {
                if (iOrdinal2 == 1) {
                    i2 = 3;
                } else if (iOrdinal2 != 2) {
                    i3 = 5;
                    if (iOrdinal2 != 3) {
                        if (iOrdinal2 != 4) {
                            if (iOrdinal2 != 5) {
                                throw new IllegalArgumentException("unknown enum value: ".concat(eycwVar.toString()));
                            }
                            i2 = 1;
                        }
                    }
                } else {
                    i2 = 4;
                }
                emwtVarL.copyOnWrite();
                emwy emwyVar52 = (emwy) emwtVarL.instance;
                emwyVar52.d = Integer.valueOf(i2 - 1);
                emwyVar52.c = 7;
            }
        }
        return (emwy) emwtVarL.build();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String k() {
        return d().isPresent() ? (String) d().map(new Function() { // from class: atbl
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((CronetException) obj).getMessage();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).orElse("") : (String) e().map(new Function() { // from class: atbm
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((Throwable) obj).getMessage();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).orElse("");
    }
}
