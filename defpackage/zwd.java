package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class zwd extends fcyz implements fdaw {
    /* synthetic */ Object a;
    /* synthetic */ Object b;
    /* synthetic */ Object c;
    /* synthetic */ Object d;
    final /* synthetic */ ajlt e;
    final /* synthetic */ boolean f;
    final /* synthetic */ zwe g;
    final /* synthetic */ boolean h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zwd(ajlt ajltVar, boolean z, zwe zweVar, boolean z2, fcxy fcxyVar) {
        super(5, fcxyVar);
        this.e = ajltVar;
        this.f = z;
        this.g = zweVar;
        this.h = z2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdaw
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        zwd zwdVar = new zwd(this.e, this.f, this.g, this.h, (fcxy) obj5);
        zwdVar.a = (ajlk) obj;
        zwdVar.b = (vwv) obj2;
        zwdVar.c = (ekgb) obj3;
        zwdVar.d = (aoer) obj4;
        return zwdVar.b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:60:0x013f */
    /* JADX DEBUG: Multi-variable search result rejected for r7v3, resolved type: aoer */
    /* JADX DEBUG: Multi-variable search result rejected for r7v4, resolved type: aoer */
    /* JADX DEBUG: Multi-variable search result rejected for r7v5, resolved type: aoer */
    /* JADX DEBUG: Multi-variable search result rejected for r7v6, resolved type: aoer */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0168  */
    /* JADX WARN: Type inference failed for: r1v0, types: [ajlk, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, vwv] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Iterable, java.lang.Object, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r4v0, types: [aoer, java.lang.Object] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fctl.b(obj);
        ?? r1 = this.a;
        ?? r2 = this.b;
        ?? r3 = this.c;
        ?? r4 = this.d;
        ajlt ajltVar = this.e;
        ajls ajlsVarA = ajltVar.a();
        ajls ajlsVar = ajls.b;
        boolean z = true;
        boolean z2 = ajlsVarA == ajlsVar || (this.f && zwe.e(ajltVar));
        boolean z3 = this.h && zwe.e(ajltVar);
        boolean z4 = ajltVar.a() == ajlsVar && r1.c() == ajlj.GROUP;
        if ((r3 instanceof Collection) && r3.isEmpty()) {
            if (ajltVar.C() == 3) {
            }
            z = false;
        } else {
            Iterator it = r3.iterator();
            while (it.hasNext()) {
                alqm alqmVarG = ((ResolvedRecipient) it.next()).g();
                if (alqmVarG.s() || alqmVarG.C()) {
                    ekrw ekrwVarE = zwe.a.e();
                    ekrwVarE.X(eksq.a, "BugleReplies");
                    ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/conversation2/replies/ReplyReactConditionsValidatorImpl$createCanReplyReactFlow$2", "invokeSuspend", 89, "ReplyReactConditionsValidatorImpl.kt")).q("Can't reply/react reason: short code");
                    break;
                }
            }
            if (ajltVar.C() == 3) {
                ekrw ekrwVarE2 = zwe.a.e();
                ekrwVarE2.X(eksq.a, "BugleReplies");
                ((ekrd) ekrwVarE2.h("com/google/android/apps/messaging/conversation2/replies/ReplyReactConditionsValidatorImpl$createCanReplyReactFlow$2", "invokeSuspend", 92, "ReplyReactConditionsValidatorImpl.kt")).q("Can't reply/react reason: message is not interactable");
            } else {
                ajlj ajljVarC = r1.c();
                ajljVarC.getClass();
                if (!zwe.d(ajljVarC)) {
                    ekrw ekrwVarE3 = zwe.a.e();
                    ekrwVarE3.X(eksq.a, "BugleReplies");
                    ((ekrd) ekrwVarE3.h("com/google/android/apps/messaging/conversation2/replies/ReplyReactConditionsValidatorImpl$createCanReplyReactFlow$2", "invokeSuspend", 97, "ReplyReactConditionsValidatorImpl.kt")).t("Can't reply/react reason: conversation kind (%s) does not allow replies", r1.c().toString());
                } else if (r2 == 0) {
                    ekrw ekrwVarE4 = zwe.a.e();
                    ekrwVarE4.X(eksq.a, "BugleReplies");
                    ((ekrd) ekrwVarE4.h("com/google/android/apps/messaging/conversation2/replies/ReplyReactConditionsValidatorImpl$createCanReplyReactFlow$2", "invokeSuspend", 103, "ReplyReactConditionsValidatorImpl.kt")).q("Can't reply/react reason: compose is disabled");
                } else if (!r2.c()) {
                    ekrw ekrwVarE5 = zwe.a.e();
                    ekrwVarE5.X(eksq.a, "BugleReplies");
                    ((ekrd) ekrwVarE5.h("com/google/android/apps/messaging/conversation2/replies/ReplyReactConditionsValidatorImpl$createCanReplyReactFlow$2", "invokeSuspend", 106, "ReplyReactConditionsValidatorImpl.kt")).q("Can't reply/react reason: valid self identity required but not found");
                } else if (!z4) {
                    if (r4 != 0) {
                        ajmc ajmcVarD = ajltVar.d();
                        aoer aoerVarB = 0;
                        ajmq ajmqVar = ajmcVarD instanceof ajmq ? (ajmq) ajmcVarD : null;
                        if (ajmqVar != null) {
                            aoerVarB = ajmqVar.c();
                        } else {
                            ajmc ajmcVarD2 = ajltVar.d();
                            ajlr ajlrVar = ajmcVarD2 instanceof ajlr ? (ajlr) ajmcVarD2 : null;
                            if (ajlrVar != null) {
                                aoerVarB = ajlrVar.b();
                            }
                        }
                        if (aoerVarB == 0 || !aoerVarB.z(r4)) {
                        }
                    }
                    ekrw ekrwVarE6 = zwe.a.e();
                    ekrwVarE6.X(eksq.a, "BugleReplies");
                    ((ekrd) ekrwVarE6.h("com/google/android/apps/messaging/conversation2/replies/ReplyReactConditionsValidatorImpl$createCanReplyReactFlow$2", "invokeSuspend", 109, "ReplyReactConditionsValidatorImpl.kt")).q("Can't reply/react reason: message has different self identity");
                } else if ((!r2.v() || !z2) && !z3) {
                    ekrw ekrwVarE7 = zwe.a.e();
                    ekrwVarE7.X(eksq.a, "BugleReplies");
                    ((ekrd) ekrwVarE7.h("com/google/android/apps/messaging/conversation2/replies/ReplyReactConditionsValidatorImpl$createCanReplyReactFlow$2", "invokeSuspend", 117, "ReplyReactConditionsValidatorImpl.kt")).q("Can't reply/react reason: replies not supported");
                }
            }
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
