package defpackage;

import com.google.android.rcs.client.messaging.MessagingResult;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class efqv extends efoz {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.efoz
    public final void b(MessagingResult messagingResult, cjiy cjiyVar) {
        switch (messagingResult.a()) {
            case 0:
                cjiyVar.copyOnWrite();
                cjjb cjjbVar = (cjjb) cjiyVar.instance;
                cjjb cjjbVar2 = cjjb.a;
                cjjbVar.d = 0;
                cjjbVar.b |= 2;
                return;
            case 1:
                cjiyVar.copyOnWrite();
                cjjb cjjbVar3 = (cjjb) cjiyVar.instance;
                cjjb cjjbVar4 = cjjb.a;
                cjjbVar3.d = 1;
                cjjbVar3.b |= 2;
                return;
            case 2:
                cjiyVar.copyOnWrite();
                cjjb cjjbVar5 = (cjjb) cjiyVar.instance;
                cjjb cjjbVar6 = cjjb.a;
                cjjbVar5.d = 2;
                cjjbVar5.b |= 2;
                return;
            case 3:
                cjiyVar.copyOnWrite();
                cjjb cjjbVar7 = (cjjb) cjiyVar.instance;
                cjjb cjjbVar8 = cjjb.a;
                cjjbVar7.d = 3;
                cjjbVar7.b |= 2;
                return;
            case 4:
                cjiyVar.copyOnWrite();
                cjjb cjjbVar9 = (cjjb) cjiyVar.instance;
                cjjb cjjbVar10 = cjjb.a;
                cjjbVar9.d = 4;
                cjjbVar9.b |= 2;
                return;
            case 5:
                cjiyVar.copyOnWrite();
                cjjb cjjbVar11 = (cjjb) cjiyVar.instance;
                cjjb cjjbVar12 = cjjb.a;
                cjjbVar11.d = 5;
                cjjbVar11.b |= 2;
                return;
            case 6:
                cjiyVar.copyOnWrite();
                cjjb cjjbVar13 = (cjjb) cjiyVar.instance;
                cjjb cjjbVar14 = cjjb.a;
                cjjbVar13.d = 6;
                cjjbVar13.b |= 2;
                return;
            case 7:
                cjiyVar.copyOnWrite();
                cjjb cjjbVar15 = (cjjb) cjiyVar.instance;
                cjjb cjjbVar16 = cjjb.a;
                cjjbVar15.d = 7;
                cjjbVar15.b |= 2;
                return;
            default:
                throw new AssertionError("unexpected state: " + messagingResult.a());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.efoz
    public final void c(MessagingResult messagingResult, cjiy cjiyVar) {
        int iB = messagingResult.b();
        if (iB == 0) {
            cjiyVar.copyOnWrite();
            cjjb cjjbVar = (cjjb) cjiyVar.instance;
            cjjb cjjbVar2 = cjjb.a;
            cjjbVar.c = 1;
            cjjbVar.b |= 1;
            return;
        }
        if (iB != 1 && iB != 2 && iB != 3) {
            switch (iB) {
                case 10:
                case 11:
                case 12:
                case 13:
                    break;
                case 14:
                case 15:
                case 16:
                    cjiyVar.copyOnWrite();
                    cjjb cjjbVar3 = (cjjb) cjiyVar.instance;
                    cjjb cjjbVar4 = cjjb.a;
                    cjjbVar3.c = 2;
                    cjjbVar3.b |= 1;
                    return;
                default:
                    throw new AssertionError("unexpected state: " + messagingResult.b());
            }
        }
        cjiyVar.copyOnWrite();
        cjjb cjjbVar5 = (cjjb) cjiyVar.instance;
        cjjb cjjbVar6 = cjjb.a;
        cjjbVar5.c = 0;
        cjjbVar5.b |= 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003d  */
    @Override // defpackage.efoz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(MessagingResult messagingResult, cjiy cjiyVar) {
        int i;
        if (messagingResult.b() >= 2) {
            cjkh cjkhVar = (cjkh) cjkk.a.createBuilder();
            int iB = messagingResult.b();
            if (iB == 0 || iB == 1 || iB == 2) {
                i = 1;
            } else {
                i = 3;
                if (iB != 3) {
                    switch (iB) {
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                            break;
                        case 14:
                            break;
                        case 15:
                            i = 4;
                            break;
                        case 16:
                            i = 2;
                            break;
                        default:
                            throw new AssertionError("unexpected state: " + messagingResult.b());
                    }
                }
            }
            cjkhVar.copyOnWrite();
            cjkk cjkkVar = (cjkk) cjkhVar.instance;
            cjkkVar.c = i - 1;
            cjkkVar.b = 1 | cjkkVar.b;
            evrj evrjVarA = evwz.a(messagingResult.c());
            cjkhVar.copyOnWrite();
            cjkk cjkkVar2 = (cjkk) cjkhVar.instance;
            evrjVarA.getClass();
            cjkkVar2.d = evrjVarA;
            cjkkVar2.b |= 2;
            cjkk cjkkVar3 = (cjkk) cjkhVar.build();
            cjiyVar.copyOnWrite();
            cjjb cjjbVar = (cjjb) cjiyVar.instance;
            cjjb cjjbVar2 = cjjb.a;
            cjkkVar3.getClass();
            cjjbVar.e = cjkkVar3;
            cjjbVar.b |= 4;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
    @Override // defpackage.efoz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(MessagingResult messagingResult, final cjiy cjiyVar) {
        Optional optionalEmpty;
        int iB = messagingResult.b();
        if (iB == 0 || iB == 1 || iB == 2 || iB == 3) {
            optionalEmpty = Optional.empty();
        } else {
            switch (iB) {
                case 10:
                case 11:
                case 12:
                case 13:
                    break;
                case 14:
                    optionalEmpty = Optional.of(cjja.FALLBACK_REQUIRED);
                    break;
                case 15:
                    optionalEmpty = Optional.of(cjja.FALLBACK_NOT_ALLOWED);
                    break;
                case 16:
                    optionalEmpty = Optional.of(cjja.FALLBACK_DEFAULT);
                    break;
                default:
                    throw new AssertionError(a.g(iB, "unexpected state: "));
            }
        }
        cjiyVar.getClass();
        optionalEmpty.ifPresent(new Consumer() { // from class: efqu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj) {
                cjiy cjiyVar2 = cjiyVar;
                cjiyVar2.copyOnWrite();
                cjjb cjjbVar = (cjjb) cjiyVar2.instance;
                cjjb cjjbVar2 = cjjb.a;
                cjjbVar.f = ((cjja) obj).e;
                cjjbVar.b |= 8;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final cjjb f(MessagingResult messagingResult) {
        cjiy cjiyVar = (cjiy) apply(messagingResult).toBuilder();
        cjiyVar.copyOnWrite();
        cjjb cjjbVar = (cjjb) cjiyVar.instance;
        cjjbVar.b &= -9;
        cjjbVar.f = 0;
        return (cjjb) cjiyVar.build();
    }
}
