package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.v7.widget.AppCompatImageView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.google.android.apps.messaging.R;
import j$.util.Optional;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class doyh extends vo {
    public static final /* synthetic */ fdeh[] a;
    public final Context d;
    public final fdjx e;
    public final dngc f;
    public final Optional g;
    public final boolean h;
    public int i;
    public fdap l;
    public final int m;
    public doxc n;
    private final dnhb s;
    public final fdcz j = new doyf(0, this);
    public final fdcz k = new doyg(0, this);
    private final fctc t = fctd.a(new fdae() { // from class: doxs
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdae
        public final Object invoke() {
            Boolean bool = (Boolean) fdct.a(this.a.g, false);
            bool.booleanValue();
            return bool;
        }
    });
    private final fctc u = fctd.a(new fdae() { // from class: doxt
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdae
        public final Object invoke() {
            doyh doyhVar = this.a;
            return Integer.valueOf(doyhVar.d.getResources().getDimensionPixelSize(true != doyhVar.H() ? R.dimen.shortcut_spacing : R.dimen.shortcut_spacing_coolranch));
        }
    });
    public final fctc o = fctd.a(new fdae() { // from class: doxu
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdae
        public final Object invoke() {
            doyh doyhVar = this.a;
            return Integer.valueOf(doyhVar.d.getResources().getDimensionPixelSize(true != doyhVar.H() ? R.dimen.shortcut_icon_size : R.dimen.shortcut_icon_width_coolranch));
        }
    });
    private final fctc v = fctd.a(new fdae() { // from class: doxv
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdae
        public final Object invoke() {
            doyh doyhVar = this.a;
            return Integer.valueOf(doyhVar.F() + ((Number) doyhVar.o.a()).intValue() + doyhVar.F());
        }
    });
    public final fctc p = fctd.a(new fdae() { // from class: doxw
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdae
        public final Object invoke() {
            return Integer.valueOf(this.a.d.getResources().getDimensionPixelSize(R.dimen.shortcut_cell_height));
        }
    });
    public final fctc q = fctd.a(new fdae() { // from class: doxx
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdae
        public final Object invoke() {
            doyh doyhVar = this.a;
            return Integer.valueOf(doyhVar.F() + ((Number) doyhVar.p.a()).intValue() + doyhVar.F());
        }
    });
    public final fctc r = fctd.a(new fdae() { // from class: doxy
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdae
        public final Object invoke() {
            return Float.valueOf(this.a.d.getResources().getDimension(R.dimen.shortcut_title_max_font_size_coolranch));
        }
    });

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        fdbv fdbvVar = new fdbv(doyh.class, "cellWidthPx", "getCellWidthPx()I", 0);
        int i = fdcj.a;
        a = new fdeh[]{fdbvVar, new fdbv(doyh.class, "cellHeightPx", "getCellHeightPx()I", 0)};
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public doyh(Context context, fdjx fdjxVar, dnhb dnhbVar, dngc dngcVar, Optional optional, doxc doxcVar, boolean z) {
        this.d = context;
        this.e = fdjxVar;
        this.s = dnhbVar;
        this.f = dngcVar;
        this.g = optional;
        this.h = z;
        this.m = fddu.g(doxcVar.a.size(), 7);
        this.n = doxcVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int F() {
        return ((Number) this.u.a()).intValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r6v3, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object G(doxa doxaVar, View view, fcxy fcxyVar) throws Throwable {
        doye doyeVar;
        View view2;
        if (fcxyVar instanceof doye) {
            doyeVar = (doye) fcxyVar;
            int i = doyeVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                doyeVar.d = i - Integer.MIN_VALUE;
            } else {
                doyeVar = new doye(this, fcxyVar);
            }
        }
        Object objB = doyeVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = doyeVar.d;
        if (i2 == 0) {
            fctl.b(objB);
            dnhb dnhbVar = this.s;
            List list = doxaVar.c;
            doyeVar.e = doxaVar;
            doyeVar.a = view;
            doyeVar.d = 1;
            objB = dnhbVar.b(list, doyeVar);
            view2 = view;
            if (objB == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj = doyeVar.a;
            doxaVar = doyeVar.e;
            fctl.b(objB);
            view2 = obj;
        }
        if (((Boolean) objB).booleanValue()) {
            doxaVar.d.invoke(view2);
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean H() {
        return ((Boolean) this.t.a()).booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vo
    public final int a() {
        return this.n.a.size();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vo
    public final /* bridge */ /* synthetic */ wv e(ViewGroup viewGroup, int i) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(true != H() ? R.layout.shortcut_item : R.layout.shortcut_item_coolranch, viewGroup, false);
        AppCompatImageView appCompatImageView = (AppCompatImageView) viewInflate.findViewById(R.id.shortcut_icon);
        appCompatImageView.setBackgroundResource(R.drawable.shortcut_icon_shape);
        TextView textView = (TextView) viewInflate.findViewById(R.id.shortcut_title);
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) viewInflate.findViewById(R.id.shortcut_badge_icon);
        viewInflate.getClass();
        appCompatImageView.getClass();
        textView.getClass();
        appCompatImageView2.getClass();
        return new doyd(this, viewInflate, appCompatImageView, textView, appCompatImageView2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vo
    public final /* bridge */ /* synthetic */ void g(wv wvVar, int i) {
        View.OnClickListener onClickListener;
        final doyd doydVar = (doyd) wvVar;
        doydVar.getClass();
        final doxa doxaVar = (doxa) this.n.a.get(i);
        doxaVar.getClass();
        int i2 = doxaVar.a;
        View view = doydVar.s;
        view.setContentDescription(view.getResources().getString(i2));
        ley.p(view, new dphj(new fdap() { // from class: doxz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                lhg lhgVar = (lhg) obj;
                int i3 = doyd.x;
                lhgVar.getClass();
                lhgVar.M("button");
                return fctx.a;
            }
        }));
        List list = doxaVar.c;
        final doyh doyhVar = doydVar.w;
        if (list.isEmpty()) {
            final fdap fdapVar = doxaVar.d;
            onClickListener = new View.OnClickListener() { // from class: doya
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    int i3 = doyd.x;
                    fdapVar.invoke(view2);
                }
            };
        } else {
            onClickListener = new View.OnClickListener() { // from class: doyb
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    doyh doyhVar2 = this.a;
                    fdil.d(doyhVar2.e, null, null, new doyc(doyhVar2, doxaVar, doydVar, null), 3);
                }
            };
        }
        view.setOnClickListener(doyhVar.f.a("ShortcutsAdapter.ViewHolder#onClick", onClickListener));
        if (!doyhVar.H()) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            layoutParams.height = ((Number) doyhVar.k.c(a[1])).intValue();
            view.setLayoutParams(layoutParams);
        }
        AppCompatImageView appCompatImageView = doydVar.t;
        dowz dowzVar = doxaVar.b;
        if (doyhVar.H()) {
            appCompatImageView.setImageResource(dowzVar.a);
            appCompatImageView.setBackgroundResource(R.drawable.shortcut_icon_background_coolranch);
            fdap fdapVar2 = doyhVar.l;
            if (fdapVar2 != null) {
                fdapVar2.invoke(appCompatImageView);
            }
        } else {
            appCompatImageView.setImageResource(dowzVar.a);
            dowy dowyVar = dowzVar.b;
            Context context = appCompatImageView.getContext();
            context.getClass();
            Drawable drawable = appCompatImageView.getDrawable();
            drawable.getClass();
            dowyVar.b.b(context, drawable);
            appCompatImageView.setBackgroundResource(R.drawable.shortcut_icon_shape);
            Context context2 = appCompatImageView.getContext();
            context2.getClass();
            Drawable background = appCompatImageView.getBackground();
            background.getClass();
            dowyVar.a.b(context2, background);
        }
        doydVar.v.setVisibility(8);
        TextView textView = doydVar.u;
        textView.setText(i2);
        if (doyhVar.H()) {
            textView.setTextSize(0, fddu.d(textView.getTextSize(), ((Number) doyhVar.r.a()).floatValue()));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int l() {
        return ((Number) this.v.a()).intValue();
    }
}
