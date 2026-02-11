package defpackage;

import android.text.TextUtils;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.message.part.MessagePartCoreData;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Collection;
import j$.util.function.Predicate$CC;
import java.util.List;
import java.util.function.Predicate;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bagw {
    public static final cqce a = cqce.g("BugleAction", "DraftMessageUtils");
    public final fcsu b;
    public final fcsu c;
    public final fcsu d;
    public final fcsu e;
    public final fcsu f;
    public final fcsu g;
    public final awhr h;
    public final eosc i;
    private final fcsu j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bagw(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, awhr awhrVar, eosc eoscVar) {
        this.b = fcsuVar;
        this.c = fcsuVar2;
        this.d = fcsuVar3;
        this.j = fcsuVar4;
        this.e = fcsuVar5;
        this.f = fcsuVar6;
        this.g = fcsuVar7;
        this.h = awhrVar;
        this.i = eoscVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a(String str, int i, List list, String str2) {
        boolean z;
        cbpr cbprVar = (cbpr) this.j.b();
        if (str != null) {
            cbprVar.b(i, str);
        }
        if (!((Boolean) cgwx.a.e()).booleanValue() ? list == null || list.isEmpty() || (list.size() <= 1 && ((MessagePartCoreData) list.get(0)).bv()) : list == null || Collection.EL.stream(list).noneMatch(new Predicate() { // from class: bagt
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Predicate and(Predicate predicate) {
                return Predicate$CC.$default$and(this, predicate);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Predicate
            /* renamed from: negate */
            public final /* synthetic */ Predicate mo538negate() {
                return Predicate$CC.$default$negate(this);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Predicate or(Predicate predicate) {
                return Predicate$CC.$default$or(this, predicate);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                MessagePartCoreData messagePartCoreData = (MessagePartCoreData) obj;
                return (messagePartCoreData.bv() || messagePartCoreData.G() == bvdr.GOOGLE_PHOTOS_LINK) ? false : true;
            }
        })) {
            z = cbprVar.c();
        }
        cqbd cqbdVarA = a.a();
        cqbdVarA.I("msg");
        cqbdVarA.I(true != z ? "Sms" : "Mms");
        cqbdVarA.I("because");
        cqbdVarA.I(str2);
        cqbdVarA.r();
        return z ? 1 : 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju b(final ConversationIdType conversationIdType, final ekgb ekgbVar, final String str, final String str2, final List list, final int i, final boolean z, final boolean z2) {
        return eijx.h(new eooy() { // from class: bagv
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooy
            public final ListenableFuture a() {
                final bagw bagwVar = this.a;
                bapl baplVar = (bapl) bagwVar.c.b();
                ConversationIdType conversationIdType2 = conversationIdType;
                bajf bajfVarA = baplVar.a(conversationIdType2);
                if (bajfVarA == null) {
                    cqaz.c("Trying to determine message protocol type for a non-existent conversation");
                    return eijx.e(-1);
                }
                int iE = bajfVarA.E();
                int iD = bajfVarA.d();
                if (iE == 2) {
                    bagw.a.m("msg Rcs because in Rcs group.");
                    return eijx.e(3);
                }
                if (z2) {
                    bagw.a.m("msg Rcs because it's with bot recipient(s).");
                    return eijx.e(3);
                }
                if (z) {
                    bagw.a.m("msg Mms because told explicitly.");
                    return eijx.e(1);
                }
                if (!TextUtils.isEmpty(str)) {
                    bagw.a.m("msg Mms because has subject.");
                    return eijx.e(1);
                }
                if (((bakt) bagwVar.b.b()).ab(conversationIdType2)) {
                    bagw.a.m("msg Mms because receiver is email.");
                    return eijx.e(1);
                }
                final int i2 = i;
                if (iE == 1) {
                    if (((cmuq) bagwVar.e.b()).d(i2)) {
                        bagw.a.m("msg Mms because in Mms group.");
                        return eijx.e(1);
                    }
                    bagw.a.m("msg Sms because group Mms is disabled.");
                    return eijx.e(0);
                }
                final List list2 = list;
                final String str3 = str2;
                if (iD == 1) {
                    return eijx.e(Integer.valueOf(bagwVar.a(str3, i2, list2, "conversation forced to xMS")));
                }
                if (iD == 2) {
                    return eijx.e(Integer.valueOf(bagwVar.a(str3, i2, list2, "conversation latched to xMS")));
                }
                alqm alqmVar = (alqm) ekgbVar.get(0);
                if (i2 > 0) {
                    ((ains) bagwVar.g.b()).e("Bugle.Dsdr.DraftMessageUtilsSubId", 4);
                } else if (i2 == 0) {
                    ((ains) bagwVar.g.b()).e("Bugle.Dsdr.DraftMessageUtilsSubId", 3);
                } else if (i2 == -1) {
                    ((ains) bagwVar.g.b()).e("Bugle.Dsdr.DraftMessageUtilsSubId", 2);
                } else {
                    ((ains) bagwVar.g.b()).e("Bugle.Dsdr.DraftMessageUtilsSubId", 1);
                }
                boolean z3 = ((chza) ((cqbm) bagwVar.d.b()).a()).f(i2) == enwr.AVAILABLE;
                fcsu fcsuVar = bagwVar.f;
                if (z3 != ((dggw) fcsuVar.b()).w(i2)) {
                    ((ains) bagwVar.g.b()).e("Bugle.Dsdr.ProvisioningApiDiff", ((dggw) fcsuVar.b()).c(i2).a.N);
                }
                return !((dggw) fcsuVar.b()).w(i2) ? eijx.e(Integer.valueOf(bagwVar.a(str3, i2, list2, "Sender not RCS available"))) : bagwVar.h.c(alqmVar).h(new ejvr() { // from class: bagu
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj) {
                        if (((awhp) obj).g()) {
                            bagw.a.m("msg Rcs: both sender/receiver ready for rcs.");
                            return 3;
                        }
                        List list3 = list2;
                        int i3 = i2;
                        return Integer.valueOf(bagwVar.a(str3, i3, list3, "Receiver not RCS capable"));
                    }
                }, bagwVar.i);
            }
        }, this.i);
    }
}
