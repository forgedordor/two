package com.google.android.libraries.onegoogle.account.disc;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.apps.messaging.R;
import com.google.android.libraries.onegoogle.account.disc.AccountParticleDisc;
import com.google.android.libraries.onegoogle.account.disc.AvatarView;
import com.google.android.libraries.onegoogle.account.disc.DrawableBadgeViewHolder;
import defpackage.dxxk;
import defpackage.dxye;
import defpackage.dxyi;
import defpackage.dxyj;
import defpackage.dxyz;
import defpackage.dxza;
import defpackage.dxzc;
import defpackage.dxze;
import defpackage.dxzf;
import defpackage.dxzh;
import defpackage.dxzs;
import defpackage.dxzu;
import defpackage.dxzw;
import defpackage.dyaa;
import defpackage.dyqw;
import defpackage.dyrf;
import defpackage.dyyb;
import defpackage.ecem;
import defpackage.ejud;
import defpackage.ejwi;
import defpackage.ejwl;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: PG */
/* loaded from: classes4.dex */
public class AccountParticleDisc<AccountT> extends FrameLayout {
    public final AvatarView a;
    public final BadgeFrameLayout b;
    public final RingFrameLayout c;
    public final dxzu d;
    public final dxzw e;
    public DrawableBadgeViewHolder f;
    public dyaa g;
    public boolean h;
    public boolean i;
    public dxyj j;
    public dxzh k;
    public Object l;
    public dxzf m;
    public dxxk n;
    public ejwi o;
    private final boolean p;
    private final CopyOnWriteArrayList q;
    private final dxze r;
    private final boolean s;
    private final int t;
    private dyyb u;
    private ejwi v;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public AccountParticleDisc(Context context) {
        this(context, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dxyz b(dxzf dxzfVar) {
        dxzc dxzcVar;
        if (dxzfVar == null || (dxzcVar = dxzfVar.a) == null) {
            return null;
        }
        return (dxyz) dxzcVar.a().f();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void u() {
        dyyb dyybVar = this.u;
        if (dyybVar == null) {
            return;
        }
        DrawableBadgeViewHolder drawableBadgeViewHolder = this.f;
        if (drawableBadgeViewHolder != null) {
            drawableBadgeViewHolder.c = dyybVar;
            if (drawableBadgeViewHolder.e != null) {
                BadgeFrameLayout badgeFrameLayout = drawableBadgeViewHolder.a;
                badgeFrameLayout.gW(dyybVar);
                badgeFrameLayout.c(dyybVar, drawableBadgeViewHolder.e);
            }
        }
        dyaa dyaaVar = this.g;
        if (dyaaVar != null) {
            dyyb dyybVar2 = this.u;
            dyaaVar.d = dyybVar2;
            if (dyaaVar.c != null) {
                RingFrameLayout ringFrameLayout = dyaaVar.b;
                ringFrameLayout.gW(dyybVar2);
                ringFrameLayout.c(dyybVar2, dyaaVar.c);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int a() {
        return this.a.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final dxza c() {
        dxzc dxzcVar;
        dxzf dxzfVar = this.m;
        dxyz dxyzVar = (dxzfVar == null || (dxzcVar = dxzfVar.a) == null) ? null : (dxyz) dxzcVar.a().f();
        if (dxyzVar == null) {
            return null;
        }
        return dxyzVar.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ejwi d() {
        ecem.c();
        if (!this.i) {
            return ejud.a;
        }
        dxzu dxzuVar = this.d;
        ecem.c();
        Object obj = dxzuVar.c;
        if (obj == null) {
            return ejud.a;
        }
        dxzh dxzhVar = dxzuVar.b;
        if (dxzhVar != null) {
            ejwi ejwiVarA = dxzu.a(dxzhVar.a(obj));
            if (ejwiVarA.g()) {
                return ejwiVarA;
            }
        }
        dxzh dxzhVar2 = dxzuVar.a;
        return dxzhVar2 != null ? dxzu.a(dxzhVar2.a(dxzuVar.c)) : ejud.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String e() {
        if (this.o.g()) {
            return ((dxyi) this.o.c()).a;
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(dxye dxyeVar) {
        this.q.add(dxyeVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g(dyyb dyybVar) {
        if (this.h || this.i) {
            this.u = dyybVar;
            u();
            if (this.h) {
                BadgeFrameLayout badgeFrameLayout = this.b;
                badgeFrameLayout.d();
                badgeFrameLayout.b(dyybVar);
            }
            if (this.i) {
                RingFrameLayout ringFrameLayout = this.c;
                ringFrameLayout.d();
                ringFrameLayout.b(dyybVar);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h() {
        if (this.h) {
            return;
        }
        ejwl.m(!s(), "enableBadges is only allowed before calling initialize.");
        this.h = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i(dxyj dxyjVar, final dxxk dxxkVar) {
        dxyjVar.getClass();
        this.j = dxyjVar;
        this.n = dxxkVar;
        if (this.s && this.v.g()) {
            int iIntValue = this.t - ((Integer) this.v.c()).intValue();
            int paddingLeft = (iIntValue - getPaddingLeft()) - getPaddingRight();
            int paddingTop = (iIntValue - getPaddingTop()) - getPaddingBottom();
            int iMax = Math.max(0, (int) Math.ceil(paddingLeft / 2.0f));
            int iMax2 = Math.max(0, (int) Math.ceil(paddingTop / 2.0f));
            setPadding(getPaddingLeft() + iMax, getPaddingTop() + iMax2, getPaddingRight() + iMax, getPaddingBottom() + iMax2);
        }
        if (this.h) {
            setClipChildren(false);
            setClipToPadding(false);
        }
        dyrf.a(new Runnable() { // from class: dxxz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                AccountParticleDisc accountParticleDisc = this.a;
                final dxzo dxzoVar = new dxzo(accountParticleDisc.getResources());
                final dxxk dxxkVar2 = dxxkVar;
                dxzh dxzhVar = new dxzh() { // from class: dxzn
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    /* JADX WARN: Type inference failed for: r2v0, types: [dxzm] */
                    @Override // defpackage.dxzh
                    public final dxzf a(Object obj) {
                        dxxo dxxoVarA = dxxkVar2.a(obj);
                        dxzc dxzcVarA = null;
                        if (dxxoVarA != null && ((dxxm) dxxoVarA).a) {
                            if (dxzo.a == null) {
                                dxzo.a = new dxyi(new Object() { // from class: dxzm
                                }, null, dxzoVar.b.getString(R.string.og_google_one_account_a11y), 0);
                            }
                            dxyg dxygVar = new dxyg();
                            dxygVar.b = ejwi.j(dxzo.a);
                            dxzcVarA = dxygVar.a();
                        }
                        return new dxzf(dxzcVarA);
                    }
                };
                ecem.c();
                dxzu dxzuVar = accountParticleDisc.d;
                dxzuVar.c(dxzuVar.a, dxzuVar.c);
                dxzuVar.a = dxzhVar;
                dxzuVar.b(dxzhVar, dxzuVar.c);
            }
        });
        if (this.i) {
            this.g = new dyaa(this.a, this.c);
        }
        if (this.h) {
            this.f = new DrawableBadgeViewHolder(this.b, this.a);
        }
        u();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void j() {
        Iterator it = this.q.iterator();
        while (it.hasNext()) {
            ((dxye) it.next()).a();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void k(dxye dxyeVar) {
        this.q.remove(dxyeVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void l(final Object obj) {
        dyrf.a(new Runnable() { // from class: dxyc
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
            /* JADX WARN: Removed duplicated region for block: B:17:0x0060  */
            /* JADX WARN: Removed duplicated region for block: B:20:0x007b  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x0085  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                Object obj2;
                dyaa dyaaVar;
                final AvatarView avatarView;
                DrawableBadgeViewHolder drawableBadgeViewHolder;
                final AccountParticleDisc accountParticleDisc = this.a;
                ejwl.m(accountParticleDisc.s(), "initialize must be called first");
                final Object obj3 = obj;
                Object obj4 = accountParticleDisc.l;
                boolean z = obj3 == null;
                if (obj3 == null) {
                    obj2 = null;
                } else {
                    if (obj4 != null) {
                        if (!accountParticleDisc.n.b(obj3).equals(accountParticleDisc.n.b(obj4))) {
                            accountParticleDisc.m();
                        }
                        accountParticleDisc.l = obj3;
                        dxzu dxzuVar = accountParticleDisc.d;
                        ecem.c();
                        dxzuVar.c(dxzuVar.b, dxzuVar.c);
                        dxzuVar.c(dxzuVar.a, dxzuVar.c);
                        dxzuVar.c = obj3;
                        dxzuVar.b(dxzuVar.b, obj3);
                        dxzuVar.b(dxzuVar.a, obj3);
                        accountParticleDisc.o = accountParticleDisc.d();
                        dyaaVar = accountParticleDisc.g;
                        if (dyaaVar != null) {
                            dyaaVar.b(accountParticleDisc.o);
                        }
                        avatarView = accountParticleDisc.a;
                        ecem.c();
                        avatarView.g(true ^ z);
                        Runnable runnable = new Runnable() { // from class: dxyd
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.lang.Runnable
                            public final void run() {
                                accountParticleDisc.j.a(obj3, avatarView);
                            }
                        };
                        avatarView.i = runnable;
                        if (avatarView.d != Integer.MIN_VALUE) {
                            runnable.run();
                        }
                        accountParticleDisc.q();
                        drawableBadgeViewHolder = accountParticleDisc.f;
                        if (drawableBadgeViewHolder != null) {
                            drawableBadgeViewHolder.a(AccountParticleDisc.b(accountParticleDisc.m), false);
                        }
                        accountParticleDisc.j();
                    }
                    obj2 = obj3;
                }
                if (obj2 != obj4) {
                }
                accountParticleDisc.l = obj3;
                dxzu dxzuVar2 = accountParticleDisc.d;
                ecem.c();
                dxzuVar2.c(dxzuVar2.b, dxzuVar2.c);
                dxzuVar2.c(dxzuVar2.a, dxzuVar2.c);
                dxzuVar2.c = obj3;
                dxzuVar2.b(dxzuVar2.b, obj3);
                dxzuVar2.b(dxzuVar2.a, obj3);
                accountParticleDisc.o = accountParticleDisc.d();
                dyaaVar = accountParticleDisc.g;
                if (dyaaVar != null) {
                }
                avatarView = accountParticleDisc.a;
                ecem.c();
                avatarView.g(true ^ z);
                Runnable runnable2 = new Runnable() { // from class: dxyd
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        accountParticleDisc.j.a(obj3, avatarView);
                    }
                };
                avatarView.i = runnable2;
                if (avatarView.d != Integer.MIN_VALUE) {
                }
                accountParticleDisc.q();
                drawableBadgeViewHolder = accountParticleDisc.f;
                if (drawableBadgeViewHolder != null) {
                }
                accountParticleDisc.j();
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void m() {
        AvatarView avatarView = this.a;
        avatarView.setImageDrawable(avatarView.c);
        avatarView.g(true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void n(final dxzh dxzhVar) {
        ejwl.m(this.h, "setDecorationRetriever is not allowed with false allowBadges.");
        this.k = dxzhVar;
        q();
        if (this.i) {
            dyrf.a(new Runnable() { // from class: dxxw
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    ecem.c();
                    AccountParticleDisc accountParticleDisc = this.a;
                    dxzu dxzuVar = accountParticleDisc.d;
                    dxzuVar.c(dxzuVar.b, dxzuVar.c);
                    dxzh dxzhVar2 = dxzhVar;
                    dxzuVar.b = dxzhVar2;
                    dxzuVar.b(dxzhVar2, dxzuVar.c);
                    accountParticleDisc.r();
                }
            });
        }
        p();
        j();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void o(int i) {
        int dimension;
        ejwl.m(!s(), "setMaxDiscContentSize is only allowed before calling initialize.");
        this.v = ejwi.j(Integer.valueOf(i));
        if (this.h || this.i || this.p) {
            dimension = (int) getResources().getDimension(((float) i) > getResources().getDimension(R.dimen.og_apd_min_avatar_size_for_legacy_large_ring) ? R.dimen.og_apd_min_padding_large_ring : R.dimen.og_apd_min_padding);
        } else {
            dimension = 0;
        }
        AvatarView avatarView = this.a;
        ViewGroup.LayoutParams layoutParams = avatarView.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i;
        int i2 = i - (dimension + dimension);
        avatarView.h = true;
        avatarView.i(i2);
        avatarView.e(i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void p() {
        dyrf.a(new Runnable() { // from class: dxxy
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                AccountParticleDisc accountParticleDisc = this.a;
                DrawableBadgeViewHolder drawableBadgeViewHolder = accountParticleDisc.f;
                if (drawableBadgeViewHolder != null) {
                    drawableBadgeViewHolder.a(AccountParticleDisc.b(accountParticleDisc.m), true);
                }
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void q() {
        Object obj;
        dxzf dxzfVar = this.m;
        if (dxzfVar != null) {
            dxzfVar.b(this.r);
        }
        dxzh dxzhVar = this.k;
        dxzf dxzfVarA = null;
        if (dxzhVar != null && (obj = this.l) != null) {
            dxzfVarA = dxzhVar.a(obj);
        }
        this.m = dxzfVarA;
        if (dxzfVarA != null) {
            dxzfVarA.a(this.r);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void r() {
        ecem.c();
        ejwi ejwiVarD = d();
        if (ejwiVarD.equals(this.o)) {
            return;
        }
        this.o = ejwiVarD;
        dyaa dyaaVar = this.g;
        if (dyaaVar != null) {
            ecem.c();
            dyaaVar.a(ejwiVarD, true);
        }
        j();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean s() {
        return this.j != null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void t() {
        if (this.i) {
            return;
        }
        ejwl.m(!s(), "setAllowRings is only allowed before calling initialize.");
        this.i = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public AccountParticleDisc(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.ogAccountParticleDiscStyle);
    }

    public AccountParticleDisc(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.q = new CopyOnWriteArrayList();
        this.r = new dxze() { // from class: dxya
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.dxze
            public final void a() {
                AccountParticleDisc accountParticleDisc = this.a;
                accountParticleDisc.p();
                accountParticleDisc.j();
            }
        };
        this.d = new dxzu(new dxze() { // from class: dxyb
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.dxze
            public final void a() {
                final AccountParticleDisc accountParticleDisc = this.a;
                dyrf.a(new Runnable() { // from class: dxxx
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        accountParticleDisc.r();
                    }
                });
            }
        });
        ejud ejudVar = ejud.a;
        this.v = ejudVar;
        this.o = ejudVar;
        LayoutInflater.from(context).inflate(R.layout.account_particle_disc, (ViewGroup) this, true);
        AvatarView avatarView = (AvatarView) findViewById(R.id.og_apd_internal_image_view);
        this.a = avatarView;
        this.b = (BadgeFrameLayout) findViewById(R.id.badge_wrapper);
        this.c = (RingFrameLayout) findViewById(R.id.ring_wrapper);
        this.e = new dxzw(getResources());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, dxzs.a, i, R.style.OneGoogle_AccountParticleDisc_DayNight);
        try {
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, Integer.MIN_VALUE);
            dimensionPixelSize = dimensionPixelSize == Integer.MIN_VALUE ? typedArrayObtainStyledAttributes.getDimensionPixelSize(4, Integer.MIN_VALUE) : dimensionPixelSize;
            this.p = typedArrayObtainStyledAttributes.getBoolean(0, true);
            this.i = typedArrayObtainStyledAttributes.getBoolean(1, false);
            this.s = typedArrayObtainStyledAttributes.getBoolean(3, false);
            this.t = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, getResources().getDimensionPixelSize(R.dimen.og_apd_default_disc_min_touch_target_size));
            boolean z = typedArrayObtainStyledAttributes.getBoolean(6, true);
            Paint paint = avatarView.b;
            Resources resources = avatarView.getResources();
            int i2 = R.color.google_grey100;
            paint.setColor(resources.getColor(z ? R.color.google_grey900 : R.color.google_grey100));
            avatarView.b.setAlpha(30);
            Drawable drawable = avatarView.c;
            dyqw.c(drawable, avatarView.getResources().getColor(true != z ? R.color.google_grey800 : i2));
            avatarView.c = drawable;
            avatarView.a.setColor(avatarView.getResources().getColor(true != z ? R.color.og_elevation_dark_5 : R.color.google_white));
            typedArrayObtainStyledAttributes.recycle();
            m();
            if (dimensionPixelSize != Integer.MIN_VALUE) {
                o(dimensionPixelSize);
            }
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }
}
