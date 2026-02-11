package defpackage;

import androidx.car.app.hardware.info.EnergyProfile;
import androidx.car.app.navigation.model.Maneuver;
import com.google.android.apps.messaging.shared.datamodel.data.message.part.MessagePartCoreData;
import com.google.android.ims.rcsservice.businessinfo.BasePaymentResult;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class czeq {
    private static final cqce a = cqce.g("Bugle", "MessagePartAttachmentLoggingHelper");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static emop a(MessagePartCoreData messagePartCoreData) {
        return b(messagePartCoreData, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:57:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x026d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static emop b(MessagePartCoreData messagePartCoreData, czen czenVar) {
        emop emopVarL = messagePartCoreData.L();
        String strAb = messagePartCoreData.ab();
        if (emopVarL == null) {
            if (!messagePartCoreData.bv() || strAb == null) {
                emopVarL = emop.a;
                emoo emooVar = (emoo) emopVarL.createBuilder();
                if (messagePartCoreData.K() != null) {
                    switch (messagePartCoreData.K().ordinal()) {
                        case 1:
                            a.r("Unknown source in part ".concat(String.valueOf(String.valueOf(messagePartCoreData))));
                            e(messagePartCoreData, emooVar);
                            break;
                        case 2:
                        case 24:
                        case 30:
                        case 31:
                        case 32:
                        case 36:
                        case 44:
                        case 45:
                        default:
                            throw new IllegalArgumentException("Invalid message source, number representation: " + messagePartCoreData.K().a() + ", in " + String.valueOf(messagePartCoreData));
                        case 3:
                        case 42:
                        case 43:
                        case 46:
                            empq empqVarC = c(messagePartCoreData);
                            long jK = messagePartCoreData.k();
                            int i = czel.c;
                            if (jK > 0) {
                                empqVarC.copyOnWrite();
                                emqj emqjVar = (emqj) empqVarC.instance;
                                emqj emqjVar2 = emqj.a;
                                emqjVar.b |= 16;
                                emqjVar.h = (int) (jK / 1000);
                            }
                            emps empsVar = emps.a;
                            empqVarC.copyOnWrite();
                            emqj emqjVar3 = (emqj) empqVarC.instance;
                            emqj emqjVar4 = emqj.a;
                            empsVar.getClass();
                            emqjVar3.d = empsVar;
                            emqjVar3.c = EnergyProfile.EVCONNECTOR_TYPE_OTHER;
                            emooVar.copyOnWrite();
                            emop emopVar = (emop) emooVar.instance;
                            emqj emqjVar5 = (emqj) empqVarC.build();
                            emqjVar5.getClass();
                            emopVar.f = emqjVar5;
                            emopVar.e = BasePaymentResult.ERROR_BOT_DOMAIN_NOT_WHITELISTED;
                            break;
                        case 4:
                        case 5:
                        case 37:
                        case 38:
                        case Maneuver.TYPE_DESTINATION /* 39 */:
                            empq empqVarC2 = c(messagePartCoreData);
                            long jK2 = messagePartCoreData.k();
                            elha elhaVarK = messagePartCoreData.K();
                            int i2 = czel.c;
                            if (jK2 > 0) {
                                empqVarC2.copyOnWrite();
                                emqj emqjVar6 = (emqj) empqVarC2.instance;
                                emqj emqjVar7 = emqj.a;
                                emqjVar6.b |= 16;
                                emqjVar6.h = (int) (jK2 / 1000);
                            }
                            int iOrdinal = elhaVarK.ordinal();
                            if (iOrdinal != 1) {
                                if (iOrdinal == 12) {
                                    emqe emqeVar = emqe.a;
                                    empqVarC2.copyOnWrite();
                                    emqj emqjVar8 = (emqj) empqVarC2.instance;
                                    emqj emqjVar9 = emqj.a;
                                    emqeVar.getClass();
                                    emqjVar8.d = emqeVar;
                                    emqjVar8.c = 109;
                                } else if (iOrdinal == 14 || iOrdinal == 35) {
                                    empw empwVar = empw.a;
                                    empqVarC2.copyOnWrite();
                                    emqj emqjVar10 = (emqj) empqVarC2.instance;
                                    emqj emqjVar11 = emqj.a;
                                    empwVar.getClass();
                                    emqjVar10.d = empwVar;
                                    emqjVar10.c = 103;
                                } else if (iOrdinal == 46 || iOrdinal == 3) {
                                    emps empsVar2 = emps.a;
                                    empqVarC2.copyOnWrite();
                                    emqj emqjVar12 = (emqj) empqVarC2.instance;
                                    emqj emqjVar13 = emqj.a;
                                    empsVar2.getClass();
                                    emqjVar12.d = empsVar2;
                                    emqjVar12.c = EnergyProfile.EVCONNECTOR_TYPE_OTHER;
                                } else if (iOrdinal == 4) {
                                    empy empyVar = empy.a;
                                    empqVarC2.copyOnWrite();
                                    emqj emqjVar14 = (emqj) empqVarC2.instance;
                                    emqj emqjVar15 = emqj.a;
                                    empyVar.getClass();
                                    emqjVar14.d = empyVar;
                                    emqjVar14.c = 102;
                                } else if (iOrdinal != 5) {
                                    switch (iOrdinal) {
                                        case 37:
                                            emqc emqcVar = emqc.a;
                                            empqVarC2.copyOnWrite();
                                            emqj emqjVar16 = (emqj) empqVarC2.instance;
                                            emqj emqjVar17 = emqj.a;
                                            emqcVar.getClass();
                                            emqjVar16.d = emqcVar;
                                            emqjVar16.c = 107;
                                            break;
                                        case 38:
                                            emqi emqiVar = emqi.a;
                                            empqVarC2.copyOnWrite();
                                            emqj emqjVar18 = (emqj) empqVarC2.instance;
                                            emqj emqjVar19 = emqj.a;
                                            emqiVar.getClass();
                                            emqjVar18.d = emqiVar;
                                            emqjVar18.c = 108;
                                            break;
                                        case Maneuver.TYPE_DESTINATION /* 39 */:
                                            emps empsVar3 = czel.b;
                                            empqVarC2.copyOnWrite();
                                            emqj emqjVar20 = (emqj) empqVarC2.instance;
                                            emqj emqjVar21 = emqj.a;
                                            empsVar3.getClass();
                                            emqjVar20.d = empsVar3;
                                            emqjVar20.c = EnergyProfile.EVCONNECTOR_TYPE_OTHER;
                                            break;
                                        case 40:
                                        case 41:
                                            break;
                                        case 42:
                                        case 43:
                                            break;
                                        default:
                                            czel.f(elhaVarK);
                                            break;
                                    }
                                }
                            }
                            emooVar.copyOnWrite();
                            emop emopVar2 = (emop) emooVar.instance;
                            emqj emqjVar22 = (emqj) empqVarC2.build();
                            emqjVar22.getClass();
                            emopVar2.f = emqjVar22;
                            emopVar2.e = BasePaymentResult.ERROR_BOT_DOMAIN_NOT_WHITELISTED;
                            break;
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                            czel.e(emooVar);
                            break;
                        case 10:
                            czel.c(emooVar, messagePartCoreData.k());
                            break;
                        case 11:
                        case 26:
                        case 27:
                        case 28:
                            empq empqVarC3 = c(messagePartCoreData);
                            String strValueOf = String.valueOf(messagePartCoreData.aa());
                            int i3 = czel.c;
                            emqf emqfVar = (emqf) emqg.a.createBuilder();
                            emqfVar.copyOnWrite();
                            emqg emqgVar = (emqg) emqfVar.instance;
                            strValueOf.getClass();
                            emqgVar.b = 1 | emqgVar.b;
                            emqgVar.c = strValueOf;
                            empqVarC3.copyOnWrite();
                            emqj emqjVar23 = (emqj) empqVarC3.instance;
                            emqg emqgVar2 = (emqg) emqfVar.build();
                            emqj emqjVar24 = emqj.a;
                            emqgVar2.getClass();
                            emqjVar23.d = emqgVar2;
                            emqjVar23.c = 105;
                            emooVar.copyOnWrite();
                            emop emopVar3 = (emop) emooVar.instance;
                            emqj emqjVar25 = (emqj) empqVarC3.build();
                            emqjVar25.getClass();
                            emopVar3.f = emqjVar25;
                            emopVar3.e = BasePaymentResult.ERROR_BOT_DOMAIN_NOT_WHITELISTED;
                            break;
                        case 12:
                        case 13:
                        case 14:
                        case 23:
                        case 40:
                        case 41:
                            e(messagePartCoreData, emooVar);
                            break;
                        case 15:
                        case 16:
                        case 17:
                        case 18:
                        case 21:
                        case 22:
                            a.r("Unhandled RBM-only source, number representation: " + messagePartCoreData.K().a() + " in part " + String.valueOf(messagePartCoreData));
                            break;
                        case 19:
                        case 20:
                            elha elhaVarK2 = messagePartCoreData.K();
                            int i4 = czel.c;
                            emqk emqkVar = (emqk) emqm.a.createBuilder();
                            if (elhaVarK2 == elha.MONEY_REQUEST) {
                                emqkVar.copyOnWrite();
                                emqm emqmVar = (emqm) emqkVar.instance;
                                emqmVar.c = 1;
                                emqmVar.b |= 1;
                            } else if (elhaVarK2 == elha.MONEY_SEND) {
                                emqkVar.copyOnWrite();
                                emqm emqmVar2 = (emqm) emqkVar.instance;
                                emqmVar2.c = 2;
                                emqmVar2.b |= 1;
                            } else {
                                czel.f(elhaVarK2);
                            }
                            emooVar.copyOnWrite();
                            emop emopVar4 = (emop) emooVar.instance;
                            emqm emqmVar3 = (emqm) emqkVar.build();
                            emqmVar3.getClass();
                            emopVar4.f = emqmVar3;
                            emopVar4.e = 205;
                            break;
                        case 25:
                            g(messagePartCoreData, emooVar);
                            break;
                        case 29:
                            h(emooVar);
                            break;
                        case 33:
                            f(messagePartCoreData, emooVar);
                            czel.d(emooVar, true);
                            break;
                        case 34:
                            d(messagePartCoreData, emooVar);
                            break;
                        case 35:
                            f(messagePartCoreData, emooVar);
                            czel.d(emooVar, false);
                            break;
                    }
                } else {
                    a.r("Null part source in part ".concat(String.valueOf(String.valueOf(messagePartCoreData))));
                    e(messagePartCoreData, emooVar);
                }
                emopVarL = (emop) emooVar.build();
            } else {
                int i5 = czel.c;
                emoo emooVar2 = (emoo) emop.a.createBuilder();
                emqt emqtVar = (emqt) emqu.a.createBuilder();
                int iA = (int) czel.a(strAb.length(), 5);
                emqtVar.copyOnWrite();
                emqu emquVar = (emqu) emqtVar.instance;
                emquVar.b = 1 | emquVar.b;
                emquVar.c = iA;
                emqu emquVar2 = (emqu) emqtVar.build();
                emooVar2.copyOnWrite();
                emop emopVar5 = (emop) emooVar2.instance;
                emquVar2.getClass();
                emopVar5.f = emquVar2;
                emopVar5.e = BasePaymentResult.ERROR_REQUEST_TIMEOUT;
                emopVarL = (emop) emooVar2.build();
            }
        }
        if (czenVar == null) {
            return emopVarL;
        }
        emoo emooVar3 = (emoo) emop.a.createBuilder(emopVarL);
        czenVar.a(emooVar3);
        return (emop) emooVar3.build();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static empq c(MessagePartCoreData messagePartCoreData) {
        empq empqVar = (empq) emqj.a.createBuilder();
        int iC = messagePartCoreData.c();
        empqVar.copyOnWrite();
        emqj emqjVar = (emqj) empqVar.instance;
        emqjVar.b |= 1;
        emqjVar.e = iC;
        int iB = messagePartCoreData.b();
        empqVar.copyOnWrite();
        emqj emqjVar2 = (emqj) empqVar.instance;
        emqjVar2.b |= 2;
        emqjVar2.f = iB;
        String strR = messagePartCoreData.R();
        if (strR != null) {
            empqVar.copyOnWrite();
            emqj emqjVar3 = (emqj) empqVar.instance;
            emqjVar3.b |= 8;
            emqjVar3.g = strR;
        }
        czel.b(messagePartCoreData.t(), empqVar);
        return empqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void d(MessagePartCoreData messagePartCoreData, emoo emooVar) {
        long jP = messagePartCoreData.p();
        String strR = messagePartCoreData.R();
        int i = czel.c;
        empf empfVar = (empf) empg.a.createBuilder();
        if (jP > 0) {
            if (!((Boolean) czel.a.e()).booleanValue() && jP > 2147483647L) {
                throw new IllegalArgumentException("Invalid attachment size. Size (" + jP + ") is greater than Integer.MAX_VALUE");
            }
            long jA = jP < 7500 ? 5000L : jP < 2000000 ? czel.a(jP, 10000) : jP < 10000000 ? czel.a(jP, 100000) : czel.a(jP, 1000000);
            empfVar.copyOnWrite();
            empg empgVar = (empg) empfVar.instance;
            empgVar.b |= 1;
            empgVar.c = jA;
        }
        if (strR != null) {
            empfVar.copyOnWrite();
            empg empgVar2 = (empg) empfVar.instance;
            empgVar2.b |= 2;
            empgVar2.d = strR;
        }
        emooVar.copyOnWrite();
        emop emopVar = (emop) emooVar.instance;
        empg empgVar3 = (empg) empfVar.build();
        emop emopVar2 = emop.a;
        empgVar3.getClass();
        emopVar.f = empgVar3;
        emopVar.e = 208;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void e(MessagePartCoreData messagePartCoreData, emoo emooVar) {
        if (messagePartCoreData.bk() || messagePartCoreData.bo()) {
            czel.e(emooVar);
            return;
        }
        if (messagePartCoreData.bw()) {
            h(emooVar);
            return;
        }
        if (messagePartCoreData.bj()) {
            if (messagePartCoreData.bh()) {
                g(messagePartCoreData, emooVar);
                return;
            } else {
                f(messagePartCoreData, emooVar);
                return;
            }
        }
        if (messagePartCoreData.bx()) {
            f(messagePartCoreData, emooVar);
        } else if (messagePartCoreData.bg()) {
            d(messagePartCoreData, emooVar);
        } else {
            a.n("Unable to convert part ".concat(String.valueOf(String.valueOf(messagePartCoreData))));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void f(MessagePartCoreData messagePartCoreData, emoo emooVar) {
        empq empqVarC = c(messagePartCoreData);
        emooVar.copyOnWrite();
        emop emopVar = (emop) emooVar.instance;
        emqj emqjVar = (emqj) empqVarC.build();
        emop emopVar2 = emop.a;
        emqjVar.getClass();
        emopVar.f = emqjVar;
        emopVar.e = BasePaymentResult.ERROR_BOT_DOMAIN_NOT_WHITELISTED;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void g(MessagePartCoreData messagePartCoreData, emoo emooVar) {
        empq empqVarC = c(messagePartCoreData);
        int i = czel.c;
        emqa emqaVar = emqa.a;
        empqVarC.copyOnWrite();
        emqj emqjVar = (emqj) empqVarC.instance;
        emqj emqjVar2 = emqj.a;
        emqaVar.getClass();
        emqjVar.d = emqaVar;
        emqjVar.c = 104;
        emooVar.copyOnWrite();
        emop emopVar = (emop) emooVar.instance;
        emqj emqjVar3 = (emqj) empqVarC.build();
        emop emopVar2 = emop.a;
        emqjVar3.getClass();
        emopVar.f = emqjVar3;
        emopVar.e = BasePaymentResult.ERROR_BOT_DOMAIN_NOT_WHITELISTED;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void h(emoo emooVar) {
        int i = czel.c;
        emos emosVar = (emos) emou.a.createBuilder();
        emosVar.copyOnWrite();
        emou emouVar = (emou) emosVar.instance;
        emouVar.c = 0;
        emouVar.b |= 4;
        emou emouVar2 = (emou) emosVar.build();
        emooVar.copyOnWrite();
        emop emopVar = (emop) emooVar.instance;
        emop emopVar2 = emop.a;
        emouVar2.getClass();
        emopVar.f = emouVar2;
        emopVar.e = 206;
    }
}
