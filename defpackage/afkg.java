package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import j$.time.Instant;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class afkg extends fcyz implements fdat {
    final /* synthetic */ afki a;
    final /* synthetic */ ConversationIdType b;
    final /* synthetic */ List c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public afkg(fcxy fcxyVar, afki afkiVar, ConversationIdType conversationIdType, List list) {
        super(2, fcxyVar);
        this.a = afkiVar;
        this.b = conversationIdType;
        this.c = list;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((afkg) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00aa, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0132, code lost:
    
        r1 = (defpackage.ekrd) defpackage.afki.a.g().h("com/google/android/apps/messaging/messageclassifications/ConversationClassificationPersisterImpl", "write", 156, "ConversationClassificationPersisterImpl.kt");
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0142, code lost:
    
        if (r6.b != 5) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0144, code lost:
    
        r2 = (defpackage.ezea) r6.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0149, code lost:
    
        r2 = defpackage.ezea.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x014b, code lost:
    
        r2 = defpackage.ezdz.b(r2.b);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0151, code lost:
    
        if (r2 != 0) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0153, code lost:
    
        r2 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0154, code lost:
    
        r1.r("Skipping writing classification type %d because the type was not eligible.", defpackage.ezdz.a(r2));
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x015f, code lost:
    
        r1 = (defpackage.ekrd) defpackage.afki.a.g().h("com/google/android/apps/messaging/messageclassifications/ConversationClassificationPersisterImpl", "write", 145, "ConversationClassificationPersisterImpl.kt");
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x016f, code lost:
    
        if (r6.b != 5) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0171, code lost:
    
        r2 = (defpackage.ezea) r6.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0176, code lost:
    
        r2 = defpackage.ezea.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0178, code lost:
    
        r2 = defpackage.ezdz.b(r2.b);
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x017e, code lost:
    
        if (r2 != 0) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0180, code lost:
    
        r2 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0181, code lost:
    
        r1.r("Skipping writing classification type %d because the conversation was started by the user.", defpackage.ezdz.a(r2));
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        boolean z;
        fctl.b(obj);
        ConversationIdType conversationIdType = this.b;
        conversationIdType.getClass();
        List list = this.c;
        if (!dhic.a(list)) {
            afki afkiVar = this.a;
            MessageCoreData messageCoreDataJ = ((baxe) afkiVar.b.b()).j(conversationIdType);
            Boolean boolValueOf = messageCoreDataJ != null ? Boolean.valueOf(messageCoreDataJ.cS()) : null;
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = true;
                    break;
                }
                ezgd ezgdVar = (ezgd) it.next();
                long epochMilli = afkiVar.c.f().toEpochMilli();
                ezah ezahVarB = ezah.b(ezgdVar.d);
                if (ezahVarB == null) {
                    ezahVarB = ezah.UNRECOGNIZED;
                }
                int iOrdinal = ezahVarB.ordinal();
                if (iOrdinal == 3) {
                    Instant instantOfEpochMilli = Instant.ofEpochMilli((ezgdVar.b == 4 ? (ezfl) ezgdVar.c : ezfl.a).b);
                    instantOfEpochMilli.getClass();
                    String string = tep.d(instantOfEpochMilli).toString();
                    string.getClass();
                    String[] strArr = bngz.a;
                    bngy bngyVar = new bngy();
                    bngyVar.d(conversationIdType);
                    aukf aukfVar = aukf.CONVERSATION_CLASSIFICATION_TYPE_SAVE_BIRTHDAY;
                    bngyVar.c(aukfVar);
                    long j = (-15552000000L) + epochMilli;
                    int iIntValue = bngz.c().intValue();
                    if (iIntValue < 58840) {
                        dqru.x("generated_timestamp", iIntValue);
                    }
                    bngyVar.ap(new dqty("conversation_classifications_table.generated_timestamp", 7, Long.valueOf(j)));
                    bngy[] bngyVarArr = new bngy[2];
                    bngy bngyVar2 = new bngy();
                    aukd aukdVar = aukd.CONVERSATION_CLASSIFICATION_STATE_DISMISSED;
                    int iIntValue2 = bngz.c().intValue();
                    if (iIntValue2 < 58690) {
                        dqru.x("classification_state", iIntValue2);
                    }
                    bngyVar2.ap(new dqty("conversation_classifications_table.classification_state", 1, Integer.valueOf(aukdVar == null ? 0 : aukdVar.a())));
                    bngyVarArr[0] = bngyVar2;
                    bngy bngyVar3 = new bngy();
                    long jIntValue = ((Number) tet.m.e()).intValue();
                    int iIntValue3 = bngz.c().intValue();
                    if (iIntValue3 < 58840) {
                        dqru.x("impression_count", iIntValue3);
                    }
                    bngyVar3.ap(new dqty("conversation_classifications_table.impression_count", 9, Long.valueOf(jIntValue)));
                    bngyVarArr[1] = bngyVar3;
                    bngyVar.aq(bngyVarArr);
                    bngx bngxVar = new bngx(bngyVar);
                    bngu bnguVarA = bngz.a();
                    bnguVarA.A("ConversationClassificationPersisterImpl#write");
                    bnguVarA.k(bngxVar);
                    if (bnguVarA.b().z().isEmpty()) {
                        bnfn bnfnVar = new bnfn();
                        bnfnVar.d(conversationIdType);
                        bnfnVar.c(aukfVar);
                        bnfnVar.e(string);
                        bnfnVar.f(epochMilli);
                        bnfk bnfkVarA = bnfnVar.a();
                        bngy bngyVar4 = new bngy();
                        bngyVar4.d(conversationIdType);
                        bngyVar4.c(aukfVar);
                        if (!bnfkVarA.p(new bngx(bngyVar4))) {
                            z = false;
                            break;
                        }
                    }
                } else {
                    if (iOrdinal != 4) {
                        break;
                    }
                    if (!((Boolean) ((cczi) crbf.by.get()).e()).booleanValue()) {
                        ekrd ekrdVar = (ekrd) afki.a.g().h("com/google/android/apps/messaging/messageclassifications/ConversationClassificationPersisterImpl", "write", 131, "ConversationClassificationPersisterImpl.kt");
                        int iB = ezdz.b((ezgdVar.b == 5 ? (ezea) ezgdVar.c : ezea.a).b);
                        if (iB == 0) {
                            iB = 1;
                        }
                        ekrdVar.r("Skipping writing classification type %d because it is not enabled.", ezdz.a(iB));
                    } else if (boolValueOf != null && (!boolValueOf.booleanValue() || !((Boolean) crbf.bG.e()).booleanValue())) {
                        int iB2 = ezdz.b((ezgdVar.b == 5 ? (ezea) ezgdVar.c : ezea.a).b);
                        if (iB2 == 0 || iB2 != 5) {
                            break;
                        }
                        String[] strArr2 = bngz.a;
                        bngy bngyVar5 = new bngy();
                        bngyVar5.d(conversationIdType);
                        aukf aukfVar2 = aukf.CONVERSATION_CLASSIFICATION_TYPE_PENPAL_SCAM;
                        bngyVar5.c(aukfVar2);
                        bngx bngxVar2 = new bngx(bngyVar5);
                        bngu bnguVarA2 = bngz.a();
                        bnguVarA2.A("ConversationClassificationPersisterImpl#write");
                        bnguVarA2.k(bngxVar2);
                        if (bnguVarA2.b().U()) {
                            continue;
                        } else {
                            bnfn bnfnVar2 = new bnfn();
                            bnfnVar2.d(conversationIdType);
                            bnfnVar2.c(aukfVar2);
                            bnfnVar2.b(aukd.CONVERSATION_CLASSIFICATION_STATE_GENERATED);
                            bnfnVar2.f(epochMilli);
                            bnfk bnfkVarA2 = bnfnVar2.a();
                            bngy bngyVar6 = new bngy();
                            bngyVar6.d(conversationIdType);
                            bngyVar6.c(aukfVar2);
                            if (!bnfkVarA2.p(new bngx(bngyVar6))) {
                                break;
                            }
                        }
                    } else {
                        break;
                    }
                }
            }
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        afkg afkgVar = new afkg(fcxyVar, this.a, this.b, this.c);
        afkgVar.d = obj;
        return afkgVar;
    }
}
