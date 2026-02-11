package defpackage;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.ui.animation.illustration.IllustrationViewStub;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class acvw implements adaq {
    public cpdw a;
    public IllustrationViewStub b;
    private final fcsu c;
    private final fcsu d;
    private ImageView e;
    private cpdw f;
    private final fcsu g;
    private final fcsu h;
    private final fcsu i;
    private final fcsu j;
    private final fcsu k;
    private final Context l;
    private final fcsu m;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public acvw(Context context, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8) {
        this.l = context;
        this.c = fcsuVar;
        this.g = fcsuVar3;
        this.h = fcsuVar7;
        this.d = fcsuVar4;
        this.i = fcsuVar2;
        this.j = fcsuVar6;
        this.k = fcsuVar5;
        this.m = fcsuVar8;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:44:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x016b  */
    @Override // defpackage.adaq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(adao adaoVar, boolean z) {
        rbr rbrVarD;
        if (z) {
            this.f.g(0);
            this.e.setVisibility(8);
            this.a.g(8);
        } else {
            this.f.g(8);
            this.e.setVisibility(0);
            if (this.a.h()) {
                if (adaoVar.U()) {
                    if (this.b == null) {
                        this.a.f(R.layout.cake_badge);
                        IllustrationViewStub illustrationViewStub = (IllustrationViewStub) ((FrameLayout) this.a.b()).findViewById(R.id.birthday_cake);
                        this.b = illustrationViewStub;
                        illustrationViewStub.e();
                    }
                    this.b.d(((Integer) ((cczi) tet.f.get()).e()).intValue());
                    this.a.g(0);
                } else if (((Boolean) this.h.b()).booleanValue() && adaoVar.k().aa()) {
                    ((Optional) ((eyig) this.i).a).ifPresent(new Consumer() { // from class: acvv
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Consumer
                        /* renamed from: accept */
                        public final void z(Object obj) {
                            acvw acvwVar = this.a;
                            afjw afjwVar = (afjw) obj;
                            if (acvwVar.b == null) {
                                acvwVar.a.f(afjwVar.a().b());
                                acvwVar.b = (IllustrationViewStub) ((FrameLayout) acvwVar.a.b()).findViewById(afjwVar.a().a());
                            }
                            acvwVar.b.c().requestLayout();
                            acvwVar.a.g(0);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    });
                } else if (adaoVar.k().d() == 3) {
                    if (this.b == null) {
                        this.a.f(R.layout.rcs_badge);
                        this.b = (IllustrationViewStub) ((FrameLayout) this.a.b()).findViewById(R.id.rcs_badge);
                    }
                    this.b.c().requestLayout();
                    this.a.g(0);
                } else {
                    this.a.g(8);
                }
            }
        }
        String strJ = adaoVar.k().J();
        if (strJ == null) {
            ((ehrb) this.c.b()).f(null).v(this.e);
            return;
        }
        boolean z2 = adaoVar.k().c() <= 1;
        Uri uri = Uri.parse(strJ);
        if (adaoVar.V()) {
            uri = ccwh.a;
        }
        dkpf dkpfVarA = ((cphz) this.g.b()).a(uri, z2);
        if (((aptm) this.m.b()).a()) {
            akbk akbkVar = adaoVar.k().s().a;
            if (adaoVar.k().t() == akbl.c && cdmm.d(akbkVar)) {
                rbrVarD = ((ehrb) this.c.b()).c(this.l.getDrawable(cdmi.a(adaoVar.k().c())));
            } else if (adaoVar.k().y() == bvdk.CROSS_COUNTRY_FOLDER) {
                ehrb ehrbVar = (ehrb) this.c.b();
                Context context = this.l;
                Uri uri2 = csiz.a;
                rbrVarD = ehrbVar.c(context.getDrawable(R.drawable.cross_country_avatar));
            } else {
                rbrVarD = ((ehrb) this.c.b()).d(dkpfVarA.a);
            }
        } else if (adaoVar.k().t() == akbl.c) {
        }
        Uri uri3 = dkpfVarA.d;
        rbr rbrVarD2 = ((ehrb) this.c.b()).d(uri3);
        String str = dkpfVarA.c;
        if (str != null) {
            rbrVarD = (rbr) rbrVarD.W(new ruq(str));
        }
        Boolean bool = dkpfVarA.b;
        if (bool != null && bool.booleanValue()) {
            if (!((arec) this.d.b()).a() && z2) {
                rbrVarD2 = (rbr) rbrVarD2.A();
            }
            rbrVarD = (rbr) rbrVarD.A();
        }
        if (((arec) this.d.b()).a() && cpbr.A(uri3)) {
            rbrVarD2 = (rbr) rbrVarD2.A();
        }
        rbrVarD.d(rbrVarD2).v(this.e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.adaq
    public final void c(View view) {
        this.e = (ImageView) view.findViewById(R.id.conversation_icon);
        this.f = new cpdw(view, R.id.conversation_checkmark, R.id.conversation_checkmark, R.layout.conversation_checkmark_icon);
        this.a = new cpdw(view, R.id.avatar_badge_icon, R.id.avatar_badge_icon);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.adaq
    public final void d(adan adanVar, acyx acyxVar) {
        if (((aquo) this.k.b()).a()) {
            adanVar.g(((ccwh) this.j.b()).a(acyxVar.Q(), acyxVar.J()));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.adaq
    public final boolean e(adao adaoVar, adao adaoVar2) {
        String strJ = adaoVar2.k().J();
        if (strJ == null || TextUtils.equals(strJ, adaoVar.k().J())) {
            return tet.a() && adaoVar.U() != adaoVar2.U();
        }
        return true;
    }

    @Override // defpackage.adaq
    public final /* synthetic */ adao a(adao adaoVar) {
        return adaoVar;
    }
}
