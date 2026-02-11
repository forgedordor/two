package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import java.util.ArrayList;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class xpm extends fcyz implements fdav {
    /* synthetic */ Object a;
    /* synthetic */ Object b;
    /* synthetic */ Object c;
    final /* synthetic */ xpn d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xpm(xpn xpnVar, fcxy fcxyVar) {
        super(4, fcxyVar);
        this.d = xpnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdav
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3, Object obj4) {
        xpm xpmVar = new xpm(this.d, (fcxy) obj4);
        xpmVar.a = (ekgb) obj;
        xpmVar.b = (ajlk) obj2;
        xpmVar.c = (ekgb) obj3;
        return xpmVar.b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0124  */
    /* JADX WARN: Type inference failed for: r0v0, types: [ajlk, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Iterable, java.lang.Object] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        boolean z;
        ejxr ejxrVar;
        fctl.b(obj);
        ?? r13 = this.a;
        ?? r0 = this.b;
        ?? r1 = this.c;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : r1) {
            if (((akcf) obj2).a == aukf.CONVERSATION_CLASSIFICATION_TYPE_PENPAL_SCAM) {
                arrayList.add(obj2);
            }
        }
        if (arrayList.size() > 1) {
            if (((Boolean) ((cczi) crbf.bC.get()).e()).booleanValue()) {
                ekrw ekrwVarJ = xpn.a.j();
                ekrwVarJ.X(eksq.a, "BugleSpam");
                ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/conversation2/bottomcontent/stickytoolstone/scam/PenpalScamAlertCardEligibilityCheckerImpl", "isEligibleFromPenpal", 182, "PenpalScamAlertCardEligibilityCheckerImpl.kt")).q("Penpal alert card found more than one classification for the conversation.");
            } else {
                ekrw ekrwVarI = xpn.a.i();
                ekrwVarI.X(eksq.a, "BugleSpam");
                ((ekrd) ekrwVarI.h("com/google/android/apps/messaging/conversation2/bottomcontent/stickytoolstone/scam/PenpalScamAlertCardEligibilityCheckerImpl", "isEligibleFromPenpal", 186, "PenpalScamAlertCardEligibilityCheckerImpl.kt")).q("Penpal alert card found more than one classification for the conversation.");
            }
        }
        if (arrayList.isEmpty()) {
            ekrw ekrwVarG = xpn.a.g();
            ekrwVarG.X(eksq.a, "BugleSpam");
            ((ekrd) ekrwVarG.h("com/google/android/apps/messaging/conversation2/bottomcontent/stickytoolstone/scam/PenpalScamAlertCardEligibilityCheckerImpl", "isEligibleFromPenpal", 193, "PenpalScamAlertCardEligibilityCheckerImpl.kt")).q("Penpal alert card not displayable because no scam classification was found.");
        } else {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj3 : arrayList) {
                if (((akcf) obj3).b == aukd.CONVERSATION_CLASSIFICATION_STATE_DISMISSED) {
                    arrayList2.add(obj3);
                }
            }
            if (((akcf) fcva.P(arrayList2)) == null) {
                z = true;
                ejxrVar = crbf.bC;
                if (!((Boolean) ((cczi) ejxrVar.get()).e()).booleanValue()) {
                    if (!z) {
                        return false;
                    }
                    z = true;
                }
                if (r0.c() == ajlj.ONE_ON_ONE) {
                    ekrw ekrwVarG2 = xpn.a.g();
                    ekrwVarG2.X(eksq.a, "BugleSpam");
                    ((ekrd) ekrwVarG2.h("com/google/android/apps/messaging/conversation2/bottomcontent/stickytoolstone/scam/PenpalScamAlertCardEligibilityCheckerImpl$isScamAlertCardEligible$4", "invokeSuspend", 95, "PenpalScamAlertCardEligibilityCheckerImpl.kt")).q("Penpal alert card not displayable because conversation is not 1:1.");
                    return false;
                }
                if (((Boolean) ((cczi) crbf.bz.get()).e()).booleanValue() && (r0.i() == bvdk.SPAM_FOLDER || r0.i() == bvdk.BLOCKED_FOLDER)) {
                    ekrw ekrwVarG3 = xpn.a.g();
                    ekrwVarG3.X(eksq.a, "BugleSpam");
                    ((ekrd) ekrwVarG3.h("com/google/android/apps/messaging/conversation2/bottomcontent/stickytoolstone/scam/PenpalScamAlertCardEligibilityCheckerImpl$isScamAlertCardEligible$4", "invokeSuspend", 106, "PenpalScamAlertCardEligibilityCheckerImpl.kt")).q("Penpal alert card not displayable because the conversation is in the spam folder.");
                    return false;
                }
                ResolvedRecipient resolvedRecipient = (ResolvedRecipient) fcva.P(r13);
                if (resolvedRecipient == null) {
                    ekrw ekrwVarG4 = xpn.a.g();
                    ekrwVarG4.X(eksq.a, "BugleSpam");
                    ((ekrd) ekrwVarG4.h("com/google/android/apps/messaging/conversation2/bottomcontent/stickytoolstone/scam/PenpalScamAlertCardEligibilityCheckerImpl$isScamAlertCardEligible$4", "invokeSuspend", 116, "PenpalScamAlertCardEligibilityCheckerImpl.kt")).q("Penpal alert card not displayable because no recipient was found.");
                    return false;
                }
                if (resolvedRecipient.A()) {
                    ekrw ekrwVarG5 = xpn.a.g();
                    ekrwVarG5.X(eksq.a, "BugleSpam");
                    ((ekrd) ekrwVarG5.h("com/google/android/apps/messaging/conversation2/bottomcontent/stickytoolstone/scam/PenpalScamAlertCardEligibilityCheckerImpl$isScamAlertCardEligible$4", "invokeSuspend", 123, "PenpalScamAlertCardEligibilityCheckerImpl.kt")).q("Penpal alert card not displayable because recipient is a contact.");
                    return false;
                }
                if (resolvedRecipient.z()) {
                    ekrw ekrwVarG6 = xpn.a.g();
                    ekrwVarG6.X(eksq.a, "BugleSpam");
                    ((ekrd) ekrwVarG6.h("com/google/android/apps/messaging/conversation2/bottomcontent/stickytoolstone/scam/PenpalScamAlertCardEligibilityCheckerImpl$isScamAlertCardEligible$4", "invokeSuspend", 128, "PenpalScamAlertCardEligibilityCheckerImpl.kt")).q("Penpal alert card not displayable because recipient is blocked.");
                    return false;
                }
                if (!resolvedRecipient.H().a()) {
                    ekrw ekrwVarG7 = xpn.a.g();
                    ekrwVarG7.X(eksq.a, "BugleSpam");
                    ((ekrd) ekrwVarG7.h("com/google/android/apps/messaging/conversation2/bottomcontent/stickytoolstone/scam/PenpalScamAlertCardEligibilityCheckerImpl$isScamAlertCardEligible$4", "invokeSuspend", 135, "PenpalScamAlertCardEligibilityCheckerImpl.kt")).q("Penpal alert card not displayable because recipient is not detected as spam.");
                    return false;
                }
                if (resolvedRecipient.H().c() || resolvedRecipient.H().d()) {
                    ekrw ekrwVarG8 = xpn.a.g();
                    ekrwVarG8.X(eksq.a, "BugleSpam");
                    ((ekrd) ekrwVarG8.h("com/google/android/apps/messaging/conversation2/bottomcontent/stickytoolstone/scam/PenpalScamAlertCardEligibilityCheckerImpl$isScamAlertCardEligible$4", "invokeSuspend", 142, "PenpalScamAlertCardEligibilityCheckerImpl.kt")).q("Penpal alert card not displayable because recipient was marked as spam or not spam by the user.");
                    return false;
                }
                if (((Boolean) ((cczi) ejxrVar.get()).e()).booleanValue() && !z) {
                    anzg anzgVarH = resolvedRecipient.H();
                    if (!anzgVarH.b() || !csdm.a(anzgVarH.a.o()).a.contains(csdl.l)) {
                        ekrw ekrwVarG9 = xpn.a.g();
                        ekrwVarG9.X(eksq.a, "BugleSpam");
                        ((ekrd) ekrwVarG9.h("com/google/android/apps/messaging/conversation2/bottomcontent/stickytoolstone/scam/PenpalScamAlertCardEligibilityCheckerImpl$isScamAlertCardEligible$4", "invokeSuspend", 150, "PenpalScamAlertCardEligibilityCheckerImpl.kt")).q("Penpal alert card not displayable because no MSG detection.");
                        return false;
                    }
                }
                if (crtm.a.a(resolvedRecipient.g())) {
                    ekrw ekrwVarG10 = xpn.a.g();
                    ekrwVarG10.X(eksq.a, "BugleSpam");
                    ((ekrd) ekrwVarG10.h("com/google/android/apps/messaging/conversation2/bottomcontent/stickytoolstone/scam/PenpalScamAlertCardEligibilityCheckerImpl$isScamAlertCardEligible$4", "invokeSuspend", 158, "PenpalScamAlertCardEligibilityCheckerImpl.kt")).q("Penpal alert card not displayable because recipient is allowlisted.");
                    return false;
                }
                ekrw ekrwVarG11 = xpn.a.g();
                ekrwVarG11.X(eksq.a, "BugleSpam");
                ((ekrd) ekrwVarG11.h("com/google/android/apps/messaging/conversation2/bottomcontent/stickytoolstone/scam/PenpalScamAlertCardEligibilityCheckerImpl$isScamAlertCardEligible$4", "invokeSuspend", 162, "PenpalScamAlertCardEligibilityCheckerImpl.kt")).q("Penpal alert card is displayable.");
                return true;
            }
            ekrw ekrwVarG12 = xpn.a.g();
            ekrwVarG12.X(eksq.a, "BugleSpam");
            ((ekrd) ekrwVarG12.h("com/google/android/apps/messaging/conversation2/bottomcontent/stickytoolstone/scam/PenpalScamAlertCardEligibilityCheckerImpl", "isEligibleFromPenpal", 205, "PenpalScamAlertCardEligibilityCheckerImpl.kt")).q("Penpal alert card not displayable because classification was dismissed.");
        }
        z = false;
        ejxrVar = crbf.bC;
        if (!((Boolean) ((cczi) ejxrVar.get()).e()).booleanValue()) {
        }
        if (r0.c() == ajlj.ONE_ON_ONE) {
        }
    }
}
