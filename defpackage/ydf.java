package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.MessageId;
import j$.time.Instant;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class ydf extends fcyz implements fdat {
    /* synthetic */ Object a;
    final /* synthetic */ yek b;
    final /* synthetic */ fdce c;
    final /* synthetic */ yca d;
    final /* synthetic */ zqw e;
    final /* synthetic */ aafp f;
    final /* synthetic */ boolean g;
    final /* synthetic */ boolean h;
    final /* synthetic */ int i;
    final /* synthetic */ Instant j;
    final /* synthetic */ boolean k;
    final /* synthetic */ MessageId l;
    final /* synthetic */ boolean m;
    final /* synthetic */ boolean n;
    final /* synthetic */ bxuv o;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ydf(yek yekVar, fdce fdceVar, yca ycaVar, zqw zqwVar, aafp aafpVar, boolean z, boolean z2, int i, Instant instant, boolean z3, MessageId messageId, boolean z4, boolean z5, bxuv bxuvVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = yekVar;
        this.c = fdceVar;
        this.d = ycaVar;
        this.e = zqwVar;
        this.f = aafpVar;
        this.g = z;
        this.h = z2;
        this.i = i;
        this.j = instant;
        this.k = z3;
        this.l = messageId;
        this.m = z4;
        this.n = z5;
        this.o = bxuvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ydf) c((ymx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ef  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        boolean z;
        ynj ynjVar;
        boolean z2;
        boolean z3;
        ynj ynjVar2;
        boolean z4;
        zqk zqkVar;
        boolean z5;
        bvdk bvdkVar;
        boolean z6;
        amvx amvxVarH;
        int iOrdinal;
        fctl.b(obj);
        ymx ymxVar = (ymx) this.a;
        boolean z7 = ymxVar.e() && ymxVar.a().C() != 1;
        if (z7) {
            this.b.H.f(ymxVar.a());
        }
        fdce fdceVar = this.c;
        if (fdceVar.a) {
            yek yekVar = this.b;
            ((ekrd) yjr.a.g().h("com/google/android/apps/messaging/conversation2/messagelist/message/MessageUiDataCache", "rotate", 106, "MessageUiDataCache.kt")).q("Rotating cache");
            yjr yjrVar = yekVar.u;
            ekqg it = ekpg.b(yjrVar.f, yjrVar.e).iterator();
            while (it.hasNext()) {
                yjrVar.d.remove((MessageId) it.next());
            }
            HashSet hashSet = yjrVar.f;
            yjrVar.f = yjrVar.e;
            hashSet.clear();
            yjrVar.e = hashSet;
            fdceVar.a = false;
        }
        yek yekVar2 = this.b;
        yca ycaVar = this.d;
        zqw zqwVar = this.e;
        ajlj ajljVar = ajlj.GROUP;
        ajlt ajltVarA = ymxVar.a();
        ajltVarA.getClass();
        List list = zqwVar.a;
        if (list.isEmpty()) {
            z = false;
        } else {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (fdbq.f(ajltVarA.b(), ((ajlt) it2.next()).b())) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        zqk zqkVar2 = new zqk(z, zqwVar.a(), z ? zqwVar.b : null, zqwVar.c);
        aafp aafpVar = this.f;
        if (aafpVar != null) {
            bxuv bxuvVar = this.o;
            MessageId messageIdB = ymxVar.a().b();
            if (((bxuv) aafpVar.d.get(messageIdB)) != null) {
                ynjVar = new ynj(fdbq.f(messageIdB, bxuvVar != null ? bxuvVar.a : null), aafpVar.a);
            } else {
                ynjVar = null;
            }
        }
        ajlj ajljVar2 = ycaVar.a;
        if (this.g || !yekVar2.i.c(ymxVar.a(), ajljVar2) || this.h) {
            z2 = false;
        } else {
            amvr amvrVarG = ymxVar.a().g();
            if (!crtr.e() || !((Boolean) yekVar2.I.c()).booleanValue() || !(amvrVarG instanceof amvy) || (amvxVarH = ((amvy) amvrVarG).h()) == null || (iOrdinal = amvxVarH.ordinal()) == 0 || iOrdinal == 1 || iOrdinal == 2) {
                z2 = true;
            } else {
                if (iOrdinal != 3 && iOrdinal != 4 && iOrdinal != 5) {
                    throw new fctg();
                }
                z2 = false;
            }
        }
        boolean z8 = ycaVar.d && (this.i > 1 || (((aqtg) yekVar2.A.b()).a() && ykm.r(ymxVar.a()) && ykm.s(ymxVar.a()) && ajljVar2 == ajljVar));
        if (yekVar2.t.a()) {
            ysu ysuVar = (ysu) yekVar2.s.b();
            Instant instant = this.j;
            ymxVar.getClass();
            if (((aprc) ysuVar.b.b()).a()) {
                if (instant == null || ymxVar.a().o().isAfter(instant)) {
                    if (ymxVar.g()) {
                        ekrw ekrwVarF = ysu.a.f();
                        ekrwVarF.X(eksq.a, "BugleE2eeNotice");
                        ((ekrd) ekrwVarF.h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/e2eetransientnotice/E2eeConditionsValidator", "shouldShowE2eeStatusChangeNotice", 46, "E2eeConditionsValidator.kt")).t("message %s is the first message. Should show e2ee notice.", ymxVar.a().b());
                    } else if (ymxVar.c()) {
                        ekrw ekrwVarF2 = ysu.a.f();
                        ekrwVarF2.X(eksq.a, "BugleE2eeNotice");
                        ((ekrd) ekrwVarF2.h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/e2eetransientnotice/E2eeConditionsValidator", "shouldShowE2eeStatusChangeNotice", 55, "E2eeConditionsValidator.kt")).t("message %s has e2ee status change. Should show e2ee notice.", ymxVar.a().b());
                    }
                    z3 = true;
                } else {
                    ekrw ekrwVarF3 = ysu.a.f();
                    ekrwVarF3.X(eksq.a, "BugleE2eeNotice");
                    ((ekrd) ekrwVarF3.h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/e2eetransientnotice/E2eeConditionsValidator", "shouldShowE2eeStatusChangeNotice", 36, "E2eeConditionsValidator.kt")).t("message %s is not unread or new. Shouldn't show e2ee notice.", ymxVar.a().b());
                }
                z3 = false;
            } else {
                z3 = false;
            }
        } else {
            z3 = false;
        }
        if (this.k && fdbq.f(ymxVar.a().b(), this.l)) {
            ynjVar2 = ynjVar;
            z4 = true;
        } else {
            ynjVar2 = ynjVar;
            z4 = false;
        }
        bvdk bvdkVar2 = ycaVar.b;
        yjk yjkVar = yekVar2.b;
        fdap fdapVar = yekVar2.J;
        if (ymxVar.a().e() == null) {
            fdapVar = null;
        }
        boolean z9 = ycaVar.c;
        boolean zBooleanValue = ((Boolean) yekVar2.I.c()).booleanValue();
        amwc amwcVarH = ymxVar.a().h();
        if (ajljVar2 == ajljVar) {
            zqkVar = zqkVar2;
            z5 = z9;
            bvdkVar = bvdkVar2;
            z6 = true;
        } else {
            zqkVar = zqkVar2;
            z5 = z9;
            bvdkVar = bvdkVar2;
            z6 = false;
        }
        return yjkVar.a(new yko(ymxVar, z6, bvdkVar, zqkVar, ynjVar2, z2, z5, z8, z3, z4, fdapVar, this.m, this.h, z7, zBooleanValue, false, amwcVarH != null, this.n, 885248));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        ydf ydfVar = new ydf(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, fcxyVar);
        ydfVar.a = obj;
        return ydfVar;
    }
}
