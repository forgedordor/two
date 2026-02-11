package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bade {
    private static final ekrg b = ekrg.c("com/google/android/apps/messaging/shared/datamodel/data/ConversationE2eeParticipantsProvider");
    public final fcsu a;
    private final fcsu c;
    private final fcsu d;
    private final fcyh e;
    private final aubq f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bade(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcyh fcyhVar, aubq aubqVar) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcyhVar.getClass();
        this.a = fcsuVar;
        this.c = fcsuVar2;
        this.d = fcsuVar3;
        this.e = fcyhVar;
        this.f = aubqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ConversationIdType conversationIdType, fcxy fcxyVar) throws Throwable {
        bada badaVar;
        if (fcxyVar instanceof bada) {
            badaVar = (bada) fcxyVar;
            int i = badaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                badaVar.c = i - Integer.MIN_VALUE;
            } else {
                badaVar = new bada(this, fcxyVar);
            }
        }
        Object objA = badaVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = badaVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.e);
            bacz baczVar = new bacz(null, conversationIdType);
            badaVar.c = 1;
            objA = fdin.a(fcyhVarA, baczVar, badaVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        objA.getClass();
        return objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(ConversationIdType conversationIdType, fcxy fcxyVar) throws Throwable {
        badc badcVar;
        if (fcxyVar instanceof badc) {
            badcVar = (badc) fcxyVar;
            int i = badcVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                badcVar.c = i - Integer.MIN_VALUE;
            } else {
                badcVar = new badc(this, fcxyVar);
            }
        }
        Object objA = badcVar.a;
        Object obj = fcyl.a;
        int i2 = badcVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            badcVar.d = conversationIdType;
            badcVar.c = 1;
            objA = a(conversationIdType, badcVar);
            if (objA == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            conversationIdType = badcVar.d;
            fctl.b(objA);
        }
        Iterable<ParticipantsTable.BindData> iterable = (Iterable) objA;
        ArrayList arrayList = new ArrayList(fcva.p(iterable, 10));
        for (ParticipantsTable.BindData bindData : iterable) {
            String strT = bindData.T();
            aubq aubqVarC = null;
            if (strT == null || fdgn.H(strT)) {
                ekrw ekrwVarJ = b.j();
                ekrwVarJ.X(eksq.a, "Bugle");
                ekrd ekrdVar = (ekrd) ekrwVarJ;
                ekrdVar.X(cqnc.p, bindData.R());
                ekrdVar.X(cqnc.s, conversationIdType);
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/datamodel/data/ConversationE2eeParticipantsProvider", "toChatEndpointOrNull", 123, "ConversationE2eeParticipantsProvider.kt")).q("Participant is missing normalized phone destination.");
            } else {
                try {
                    aubqVarC = ((asqx) this.c.b()).c(bindData.T());
                } catch (asrb e) {
                    ekrw ekrwVarJ2 = b.j();
                    ekrwVarJ2.X(eksq.a, "Bugle");
                    ekrd ekrdVar2 = (ekrd) ((ekrd) ekrwVarJ2).g(e);
                    ekrdVar2.X(cqnc.p, bindData.R());
                    ekrdVar2.X(cqnc.s, conversationIdType);
                    ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/datamodel/data/ConversationE2eeParticipantsProvider", "toChatEndpointOrNull", 134, "ConversationE2eeParticipantsProvider.kt")).q("Failed to convert participant to E164 phone number");
                }
            }
            arrayList.add(aubqVarC);
        }
        List listAe = fcva.ae(arrayList);
        int size = arrayList.size();
        int size2 = listAe.size();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listAe) {
            if (fdbq.f((aubq) obj2, this.f)) {
                arrayList2.add(obj2);
            } else {
                arrayList3.add(obj2);
            }
        }
        return new bacy(!((List) r12.a).isEmpty(), size > size2 ? new bacv(arrayList.isEmpty()) : new bacw(fcva.av((List) new fcti(arrayList2, arrayList3).b)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0070, code lost:
    
        if (r9 != r1) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ba, code lost:
    
        if (r9 != r1) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(ConversationIdType conversationIdType, fcxy fcxyVar) throws Throwable {
        badd baddVar;
        if (fcxyVar instanceof badd) {
            baddVar = (badd) fcxyVar;
            int i = baddVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                baddVar.c = i - Integer.MIN_VALUE;
            } else {
                baddVar = new badd(this, fcxyVar);
            }
        }
        Object objA = baddVar.a;
        Object obj = fcyl.a;
        int i2 = baddVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            baddVar.d = conversationIdType;
            baddVar.c = 1;
            objA = fdin.a(eicg.a(this.e), new badb(null, this, conversationIdType), baddVar);
            if (objA != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                fctl.b(objA);
                return ((bacy) objA).b;
            }
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
            bacy bacyVar = (bacy) objA;
            boolean z = bacyVar.a;
            bacx bacxVar = bacyVar.b;
            if (z) {
                return bacxVar;
            }
            return new bacv(true);
        }
        conversationIdType = baddVar.d;
        fctl.b(objA);
        bojh bojhVar = (bojh) objA;
        if (bojhVar != null) {
            int iK = bojhVar.k();
            if (iK == 0) {
                baddVar.d = null;
                baddVar.c = 2;
                objA = b(conversationIdType, baddVar);
            } else {
                if (iK == 1) {
                    if (((aqsz) this.d.b()).a()) {
                        return new bacw(fcvq.a);
                    }
                    throw new IllegalArgumentException("XMS groups are not supported");
                }
                if (iK != 2) {
                    Objects.toString(bojhVar);
                    throw new IllegalArgumentException("Unknown conversation type ".concat(bojhVar.toString()));
                }
                baddVar.d = null;
                baddVar.c = 3;
                objA = b(conversationIdType, baddVar);
            }
            return obj;
        }
        return new bacv(true);
    }
}
