package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.media3.ui.DefaultTimeBar;
import com.google.android.apps.messaging.R;
import com.google.android.ims.rcsservice.businessinfo.BasePaymentResult;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Formatter;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ogh extends FrameLayout {
    private static final float[] L;
    public final Formatter A;
    public final Drawable B;
    public final Drawable C;
    public final String D;
    public final String E;
    public mcg F;
    public boolean G;
    public final boolean H;
    public boolean I;
    public int J;
    public boolean K;
    private final Resources M;
    private final ofu N;
    private final RecyclerView O;
    private final TextView P;
    private final TextView Q;
    private final ImageView R;
    private final TextView S;
    private final ohq T;
    private final mcj U;
    private final mck V;
    private final Runnable W;
    public final ohe a;
    private final Drawable aa;
    private final Drawable ab;
    private final Drawable ac;
    private final Drawable ad;
    private final float ae;
    private final float af;
    private final String ag;
    private final String ah;
    private final Drawable ai;
    private final Drawable aj;
    private final String ak;
    private final String al;
    private boolean am;
    private final int an;
    private long[] ao;
    private boolean[] ap;
    private final long[] aq;
    private final boolean[] ar;
    private long as;
    private final ofi at;
    public final Class b;
    public final Method c;
    public final Method d;
    public final CopyOnWriteArrayList e;
    public final ofz f;
    public final ofw g;
    public final ogc h;
    public final oft i;
    public final PopupWindow j;
    public final int k;
    public final ImageView l;
    public final ImageView m;
    public final ImageView n;
    public final View o;
    public final View p;
    public final ImageView q;
    public final ImageView r;
    public final ImageView s;
    public final ImageView t;
    public final ImageView u;
    public final View v;
    public final View w;
    public final View x;
    public final TextView y;
    public final StringBuilder z;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        mbp.b("media3.ui");
        L = new float[]{0.25f, 0.5f, 0.75f, 1.0f, 1.25f, 1.5f, 2.0f};
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0269  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ogh(Context context) throws NoSuchMethodException, Resources.NotFoundException, ClassNotFoundException, SecurityException {
        Class<?> cls;
        Method method;
        Method method2;
        ImageView imageView;
        View viewFindViewById;
        View viewFindViewById2;
        View viewFindViewById3;
        ohq ohqVar;
        ohq ohqVar2;
        ImageView imageView2;
        ImageView imageView3;
        ImageView imageView4;
        ImageView imageView5;
        View view;
        ImageView imageView6;
        View view2;
        ImageView imageView7;
        ImageView imageView8;
        ImageView imageView9;
        super(context, null, 0);
        this.H = true;
        this.J = 5000;
        this.an = BasePaymentResult.ERROR_REQUEST_FAILED;
        LayoutInflater.from(context).inflate(R.layout.exo_player_control_view, this);
        setDescendantFocusability(262144);
        this.N = new ofu(this);
        this.e = new CopyOnWriteArrayList();
        this.U = new mcj();
        this.V = new mck();
        StringBuilder sb = new StringBuilder();
        this.z = sb;
        this.A = new Formatter(sb, Locale.getDefault());
        this.ao = new long[0];
        this.ap = new boolean[0];
        this.aq = new long[0];
        this.ar = new boolean[0];
        this.W = new Runnable() { // from class: ofp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                this.a.j();
            }
        };
        try {
            cls = Class.forName("androidx.media3.exoplayer.ExoPlayer");
            try {
                method = cls.getMethod("setScrubbingModeEnabled", Boolean.TYPE);
            } catch (ClassNotFoundException | NoSuchMethodException unused) {
                method = null;
            }
            try {
                method2 = cls.getMethod("isScrubbingModeEnabled", null);
            } catch (ClassNotFoundException | NoSuchMethodException unused2) {
                method2 = null;
                this.b = cls;
                this.c = method;
                this.d = method2;
                this.S = (TextView) findViewById(R.id.exo_duration);
                this.y = (TextView) findViewById(R.id.exo_position);
                imageView = (ImageView) findViewById(R.id.exo_subtitle);
                this.s = imageView;
                if (imageView != null) {
                }
                ImageView imageView10 = (ImageView) findViewById(R.id.exo_fullscreen);
                this.t = imageView10;
                t(imageView10, new View.OnClickListener() { // from class: ofq
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        ogh oghVar = this.a;
                        boolean z = oghVar.G;
                        boolean z2 = !z;
                        if (z == z2) {
                            return;
                        }
                        oghVar.G = z2;
                        oghVar.f(oghVar.t, z2);
                        oghVar.f(oghVar.u, z2);
                    }
                });
                ImageView imageView11 = (ImageView) findViewById(R.id.exo_minimal_fullscreen);
                this.u = imageView11;
                t(imageView11, new View.OnClickListener() { // from class: ofq
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        ogh oghVar = this.a;
                        boolean z = oghVar.G;
                        boolean z2 = !z;
                        if (z == z2) {
                            return;
                        }
                        oghVar.G = z2;
                        oghVar.f(oghVar.t, z2);
                        oghVar.f(oghVar.u, z2);
                    }
                });
                viewFindViewById = findViewById(R.id.exo_settings);
                this.v = viewFindViewById;
                if (viewFindViewById != null) {
                }
                viewFindViewById2 = findViewById(R.id.exo_playback_speed);
                this.w = viewFindViewById2;
                if (viewFindViewById2 != null) {
                }
                viewFindViewById3 = findViewById(R.id.exo_audio_track);
                this.x = viewFindViewById3;
                if (viewFindViewById3 != null) {
                }
                ohqVar = (ohq) findViewById(R.id.exo_progress);
                View viewFindViewById4 = findViewById(R.id.exo_progress_placeholder);
                if (ohqVar == null) {
                }
                ohqVar2 = this.T;
                if (ohqVar2 != null) {
                }
                Resources resources = context.getResources();
                this.M = resources;
                imageView2 = (ImageView) findViewById(R.id.exo_play_pause);
                this.n = imageView2;
                if (imageView2 != null) {
                }
                imageView3 = (ImageView) findViewById(R.id.exo_prev);
                this.l = imageView3;
                if (imageView3 != null) {
                }
                imageView4 = (ImageView) findViewById(R.id.exo_next);
                this.m = imageView4;
                if (imageView4 != null) {
                }
                Typeface typefaceB = kyy.b(context, R.font.roboto_medium_numbers);
                imageView5 = (ImageView) findViewById(R.id.exo_rew);
                TextView textView = (TextView) findViewById(R.id.exo_rew_with_amount);
                if (imageView5 == null) {
                }
                view = this.p;
                if (view != null) {
                }
                imageView6 = (ImageView) findViewById(R.id.exo_ffwd);
                TextView textView2 = (TextView) findViewById(R.id.exo_ffwd_with_amount);
                if (imageView6 == null) {
                }
                view2 = this.o;
                if (view2 != null) {
                }
                imageView7 = (ImageView) findViewById(R.id.exo_repeat_toggle);
                this.q = imageView7;
                if (imageView7 != null) {
                }
                imageView8 = (ImageView) findViewById(R.id.exo_shuffle);
                this.r = imageView8;
                if (imageView8 != null) {
                }
                this.ae = resources.getInteger(R.integer.exo_media_button_opacity_percentage_enabled) / 100.0f;
                this.af = resources.getInteger(R.integer.exo_media_button_opacity_percentage_disabled) / 100.0f;
                imageView9 = (ImageView) findViewById(R.id.exo_vr);
                this.R = imageView9;
                if (imageView9 != null) {
                }
                ohe oheVar = new ohe(this);
                this.a = oheVar;
                oheVar.v = true;
                ofz ofzVar = new ofz(this, new String[]{resources.getString(R.string.exo_controls_playback_speed), resources.getString(R.string.exo_track_selection_title_audio)}, new Drawable[]{mgb.C(context, resources, R.drawable.exo_styled_controls_speed), mgb.C(context, resources, R.drawable.exo_styled_controls_audiotrack)});
                this.f = ofzVar;
                this.k = resources.getDimensionPixelSize(R.dimen.exo_settings_offset);
                RecyclerView recyclerView = (RecyclerView) LayoutInflater.from(context).inflate(R.layout.exo_styled_settings_list, (ViewGroup) null);
                this.O = recyclerView;
                recyclerView.al(ofzVar);
                getContext();
                recyclerView.ao(new LinearLayoutManager());
                PopupWindow popupWindow = new PopupWindow((View) recyclerView, -2, -2, true);
                this.j = popupWindow;
                popupWindow.setOnDismissListener(this.N);
                this.K = true;
                this.at = new ofi(getResources());
                this.B = mgb.C(context, resources, R.drawable.exo_styled_controls_subtitle_on);
                this.C = mgb.C(context, resources, R.drawable.exo_styled_controls_subtitle_off);
                this.D = resources.getString(R.string.exo_controls_cc_enabled_description);
                this.E = resources.getString(R.string.exo_controls_cc_disabled_description);
                this.h = new ogc(this);
                this.i = new oft(this);
                this.g = new ofw(this, resources.getStringArray(R.array.exo_controls_playback_speeds), L);
                this.aa = mgb.C(context, resources, R.drawable.exo_styled_controls_play);
                this.ab = mgb.C(context, resources, R.drawable.exo_styled_controls_pause);
                this.ai = mgb.C(context, resources, R.drawable.exo_styled_controls_fullscreen_exit);
                this.aj = mgb.C(context, resources, R.drawable.exo_styled_controls_fullscreen_enter);
                mgb.C(context, resources, R.drawable.exo_styled_controls_repeat_off);
                mgb.C(context, resources, R.drawable.exo_styled_controls_repeat_one);
                mgb.C(context, resources, R.drawable.exo_styled_controls_repeat_all);
                this.ac = mgb.C(context, resources, R.drawable.exo_styled_controls_shuffle_on);
                this.ad = mgb.C(context, resources, R.drawable.exo_styled_controls_shuffle_off);
                this.ak = resources.getString(R.string.exo_controls_fullscreen_exit_description);
                this.al = resources.getString(R.string.exo_controls_fullscreen_enter_description);
                resources.getString(R.string.exo_controls_repeat_off_description);
                resources.getString(R.string.exo_controls_repeat_one_description);
                resources.getString(R.string.exo_controls_repeat_all_description);
                this.ag = resources.getString(R.string.exo_controls_shuffle_on_description);
                this.ah = resources.getString(R.string.exo_controls_shuffle_off_description);
                oheVar.j((ViewGroup) findViewById(R.id.exo_bottom_bar), true);
                oheVar.j(this.o, true);
                oheVar.j(this.p, true);
                oheVar.j(imageView3, true);
                oheVar.j(imageView4, true);
                oheVar.j(imageView8, false);
                oheVar.j(imageView, false);
                oheVar.j(imageView9, false);
                oheVar.j(imageView7, false);
                addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: ofr
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view3, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                        if (i3 - i == i7 - i5 && i4 - i2 == i8 - i6) {
                            return;
                        }
                        ogh oghVar = this.a;
                        PopupWindow popupWindow2 = oghVar.j;
                        if (popupWindow2.isShowing()) {
                            oghVar.l();
                            int width = oghVar.getWidth() - popupWindow2.getWidth();
                            int i9 = oghVar.k;
                            popupWindow2.update(view3, width - i9, (-popupWindow2.getHeight()) - i9, -1, -1);
                        }
                    }
                });
            }
        } catch (ClassNotFoundException | NoSuchMethodException unused3) {
            cls = null;
            method = null;
        }
        this.b = cls;
        this.c = method;
        this.d = method2;
        this.S = (TextView) findViewById(R.id.exo_duration);
        this.y = (TextView) findViewById(R.id.exo_position);
        imageView = (ImageView) findViewById(R.id.exo_subtitle);
        this.s = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(this.N);
        }
        ImageView imageView102 = (ImageView) findViewById(R.id.exo_fullscreen);
        this.t = imageView102;
        t(imageView102, new View.OnClickListener() { // from class: ofq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                ogh oghVar = this.a;
                boolean z = oghVar.G;
                boolean z2 = !z;
                if (z == z2) {
                    return;
                }
                oghVar.G = z2;
                oghVar.f(oghVar.t, z2);
                oghVar.f(oghVar.u, z2);
            }
        });
        ImageView imageView112 = (ImageView) findViewById(R.id.exo_minimal_fullscreen);
        this.u = imageView112;
        t(imageView112, new View.OnClickListener() { // from class: ofq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                ogh oghVar = this.a;
                boolean z = oghVar.G;
                boolean z2 = !z;
                if (z == z2) {
                    return;
                }
                oghVar.G = z2;
                oghVar.f(oghVar.t, z2);
                oghVar.f(oghVar.u, z2);
            }
        });
        viewFindViewById = findViewById(R.id.exo_settings);
        this.v = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(this.N);
        }
        viewFindViewById2 = findViewById(R.id.exo_playback_speed);
        this.w = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(this.N);
        }
        viewFindViewById3 = findViewById(R.id.exo_audio_track);
        this.x = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(this.N);
        }
        ohqVar = (ohq) findViewById(R.id.exo_progress);
        View viewFindViewById42 = findViewById(R.id.exo_progress_placeholder);
        if (ohqVar == null) {
            this.T = ohqVar;
        } else if (viewFindViewById42 != null) {
            DefaultTimeBar defaultTimeBar = new DefaultTimeBar(context, null, 0, null, R.style.ExoStyledControls_TimeBar);
            defaultTimeBar.setId(R.id.exo_progress);
            defaultTimeBar.setLayoutParams(viewFindViewById42.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) viewFindViewById42.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById42);
            viewGroup.removeView(viewFindViewById42);
            viewGroup.addView(defaultTimeBar, iIndexOfChild);
            this.T = defaultTimeBar;
        } else {
            this.T = null;
        }
        ohqVar2 = this.T;
        if (ohqVar2 != null) {
            ohqVar2.b(this.N);
        }
        Resources resources2 = context.getResources();
        this.M = resources2;
        imageView2 = (ImageView) findViewById(R.id.exo_play_pause);
        this.n = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(this.N);
        }
        imageView3 = (ImageView) findViewById(R.id.exo_prev);
        this.l = imageView3;
        if (imageView3 != null) {
            imageView3.setImageDrawable(mgb.C(context, resources2, R.drawable.exo_styled_controls_previous));
            imageView3.setOnClickListener(this.N);
        }
        imageView4 = (ImageView) findViewById(R.id.exo_next);
        this.m = imageView4;
        if (imageView4 != null) {
            imageView4.setImageDrawable(mgb.C(context, resources2, R.drawable.exo_styled_controls_next));
            imageView4.setOnClickListener(this.N);
        }
        Typeface typefaceB2 = kyy.b(context, R.font.roboto_medium_numbers);
        imageView5 = (ImageView) findViewById(R.id.exo_rew);
        TextView textView3 = (TextView) findViewById(R.id.exo_rew_with_amount);
        if (imageView5 == null) {
            imageView5.setImageDrawable(mgb.C(context, resources2, R.drawable.exo_styled_controls_simple_rewind));
            this.p = imageView5;
            this.Q = null;
        } else if (textView3 != null) {
            textView3.setTypeface(typefaceB2);
            this.Q = textView3;
            this.p = textView3;
        } else {
            this.Q = null;
            this.p = null;
        }
        view = this.p;
        if (view != null) {
            view.setOnClickListener(this.N);
        }
        imageView6 = (ImageView) findViewById(R.id.exo_ffwd);
        TextView textView22 = (TextView) findViewById(R.id.exo_ffwd_with_amount);
        if (imageView6 == null) {
            imageView6.setImageDrawable(mgb.C(context, resources2, R.drawable.exo_styled_controls_simple_fastforward));
            this.o = imageView6;
            this.P = null;
        } else if (textView22 != null) {
            textView22.setTypeface(typefaceB2);
            this.P = textView22;
            this.o = textView22;
        } else {
            this.P = null;
            this.o = null;
        }
        view2 = this.o;
        if (view2 != null) {
            view2.setOnClickListener(this.N);
        }
        imageView7 = (ImageView) findViewById(R.id.exo_repeat_toggle);
        this.q = imageView7;
        if (imageView7 != null) {
            imageView7.setOnClickListener(this.N);
        }
        imageView8 = (ImageView) findViewById(R.id.exo_shuffle);
        this.r = imageView8;
        if (imageView8 != null) {
            imageView8.setOnClickListener(this.N);
        }
        this.ae = resources2.getInteger(R.integer.exo_media_button_opacity_percentage_enabled) / 100.0f;
        this.af = resources2.getInteger(R.integer.exo_media_button_opacity_percentage_disabled) / 100.0f;
        imageView9 = (ImageView) findViewById(R.id.exo_vr);
        this.R = imageView9;
        if (imageView9 != null) {
            imageView9.setImageDrawable(mgb.C(context, resources2, R.drawable.exo_styled_controls_vr));
            u(false, imageView9);
        }
        ohe oheVar2 = new ohe(this);
        this.a = oheVar2;
        oheVar2.v = true;
        ofz ofzVar2 = new ofz(this, new String[]{resources2.getString(R.string.exo_controls_playback_speed), resources2.getString(R.string.exo_track_selection_title_audio)}, new Drawable[]{mgb.C(context, resources2, R.drawable.exo_styled_controls_speed), mgb.C(context, resources2, R.drawable.exo_styled_controls_audiotrack)});
        this.f = ofzVar2;
        this.k = resources2.getDimensionPixelSize(R.dimen.exo_settings_offset);
        RecyclerView recyclerView2 = (RecyclerView) LayoutInflater.from(context).inflate(R.layout.exo_styled_settings_list, (ViewGroup) null);
        this.O = recyclerView2;
        recyclerView2.al(ofzVar2);
        getContext();
        recyclerView2.ao(new LinearLayoutManager());
        PopupWindow popupWindow2 = new PopupWindow((View) recyclerView2, -2, -2, true);
        this.j = popupWindow2;
        popupWindow2.setOnDismissListener(this.N);
        this.K = true;
        this.at = new ofi(getResources());
        this.B = mgb.C(context, resources2, R.drawable.exo_styled_controls_subtitle_on);
        this.C = mgb.C(context, resources2, R.drawable.exo_styled_controls_subtitle_off);
        this.D = resources2.getString(R.string.exo_controls_cc_enabled_description);
        this.E = resources2.getString(R.string.exo_controls_cc_disabled_description);
        this.h = new ogc(this);
        this.i = new oft(this);
        this.g = new ofw(this, resources2.getStringArray(R.array.exo_controls_playback_speeds), L);
        this.aa = mgb.C(context, resources2, R.drawable.exo_styled_controls_play);
        this.ab = mgb.C(context, resources2, R.drawable.exo_styled_controls_pause);
        this.ai = mgb.C(context, resources2, R.drawable.exo_styled_controls_fullscreen_exit);
        this.aj = mgb.C(context, resources2, R.drawable.exo_styled_controls_fullscreen_enter);
        mgb.C(context, resources2, R.drawable.exo_styled_controls_repeat_off);
        mgb.C(context, resources2, R.drawable.exo_styled_controls_repeat_one);
        mgb.C(context, resources2, R.drawable.exo_styled_controls_repeat_all);
        this.ac = mgb.C(context, resources2, R.drawable.exo_styled_controls_shuffle_on);
        this.ad = mgb.C(context, resources2, R.drawable.exo_styled_controls_shuffle_off);
        this.ak = resources2.getString(R.string.exo_controls_fullscreen_exit_description);
        this.al = resources2.getString(R.string.exo_controls_fullscreen_enter_description);
        resources2.getString(R.string.exo_controls_repeat_off_description);
        resources2.getString(R.string.exo_controls_repeat_one_description);
        resources2.getString(R.string.exo_controls_repeat_all_description);
        this.ag = resources2.getString(R.string.exo_controls_shuffle_on_description);
        this.ah = resources2.getString(R.string.exo_controls_shuffle_off_description);
        oheVar2.j((ViewGroup) findViewById(R.id.exo_bottom_bar), true);
        oheVar2.j(this.o, true);
        oheVar2.j(this.p, true);
        oheVar2.j(imageView3, true);
        oheVar2.j(imageView4, true);
        oheVar2.j(imageView8, false);
        oheVar2.j(imageView, false);
        oheVar2.j(imageView9, false);
        oheVar2.j(imageView7, false);
        addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: ofr
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view3, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                if (i3 - i == i7 - i5 && i4 - i2 == i8 - i6) {
                    return;
                }
                ogh oghVar = this.a;
                PopupWindow popupWindow22 = oghVar.j;
                if (popupWindow22.isShowing()) {
                    oghVar.l();
                    int width = oghVar.getWidth() - popupWindow22.getWidth();
                    int i9 = oghVar.k;
                    popupWindow22.update(view3, width - i9, (-popupWindow22.getHeight()) - i9, -1, -1);
                }
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v1, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final ekgb s(mcs mcsVar, int i) throws Resources.NotFoundException {
        int i2;
        String strB;
        String strD;
        String str;
        ekfw ekfwVar = new ekfw();
        int i3 = 0;
        while (true) {
            ekgb ekgbVar = mcsVar.b;
            if (i3 >= ekgbVar.size()) {
                return ekfwVar.g();
            }
            mcr mcrVar = (mcr) ekgbVar.get(i3);
            if (mcrVar.a() == i) {
                for (int i4 = 0; i4 < mcrVar.a; i4++) {
                    if (mcrVar.d(i4)) {
                        mau mauVarB = mcrVar.b(i4);
                        if ((mauVarB.e & 2) == 0) {
                            ofi ofiVar = this.at;
                            int iB = mbw.b(mauVarB.o);
                            if (iB == -1) {
                                String str2 = mauVarB.k;
                                if (str2 != null) {
                                    i2 = 0;
                                    for (String str3 : mgb.aj(str2)) {
                                        strD = mbw.d(str3);
                                        if (strD != null && mbw.l(strD)) {
                                            break;
                                        }
                                    }
                                } else {
                                    i2 = 0;
                                }
                                strD = null;
                                if (strD == null) {
                                    if (str2 == null) {
                                        str = null;
                                        if (str == null) {
                                            iB = (mauVarB.v == -1 && mauVarB.w == -1) ? (mauVarB.G == -1 && mauVarB.H == -1) ? -1 : 1 : 2;
                                        }
                                    } else {
                                        String[] strArrAj = mgb.aj(str2);
                                        int length = strArrAj.length;
                                        for (int i5 = i2; i5 < length; i5++) {
                                            String strD2 = mbw.d(strArrAj[i5]);
                                            if (strD2 != null && mbw.i(strD2)) {
                                                str = strD2;
                                                break;
                                            }
                                        }
                                        str = null;
                                        if (str == null) {
                                        }
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            String string = "";
                            if (iB == 2) {
                                String strC = ofiVar.c(mauVarB);
                                int i6 = mauVarB.v;
                                int i7 = mauVarB.w;
                                if (i6 != -1 && i7 != -1) {
                                    Resources resources = ofiVar.a;
                                    Integer numValueOf = Integer.valueOf(i6);
                                    Integer numValueOf2 = Integer.valueOf(i7);
                                    Object[] objArr = new Object[2];
                                    objArr[i2] = numValueOf;
                                    objArr[1] = numValueOf2;
                                    string = resources.getString(R.string.exo_track_resolution, objArr);
                                }
                                strB = ofiVar.d(strC, string, ofiVar.a(mauVarB));
                            } else if (iB == 1) {
                                String strB2 = ofiVar.b(mauVarB);
                                int i8 = mauVarB.G;
                                if (i8 != -1 && i8 > 0) {
                                    string = i8 != 1 ? i8 != 2 ? (i8 == 6 || i8 == 7) ? ofiVar.a.getString(R.string.exo_track_surround_5_point_1) : i8 != 8 ? ofiVar.a.getString(R.string.exo_track_surround) : ofiVar.a.getString(R.string.exo_track_surround_7_point_1) : ofiVar.a.getString(R.string.exo_track_stereo) : ofiVar.a.getString(R.string.exo_track_mono);
                                }
                                strB = ofiVar.d(strB2, string, ofiVar.a(mauVarB));
                            } else {
                                strB = ofiVar.b(mauVarB);
                            }
                            if (strB.length() == 0) {
                                String str4 = mauVarB.d;
                                if (str4 == null || str4.trim().isEmpty()) {
                                    strB = ofiVar.a.getString(R.string.exo_track_unknown);
                                } else {
                                    Resources resources2 = ofiVar.a;
                                    Object[] objArr2 = new Object[1];
                                    objArr2[i2] = str4;
                                    strB = resources2.getString(R.string.exo_track_unknown_name, objArr2);
                                }
                            }
                            ekfwVar.h(new ogd(mcsVar, i3, i4, strB));
                        }
                    }
                }
            }
            i3++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void t(View view, View.OnClickListener onClickListener) {
        if (view == null) {
            return;
        }
        view.setVisibility(8);
        view.setOnClickListener(onClickListener);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void u(boolean z, View view) {
        if (view == null) {
            return;
        }
        view.setEnabled(z);
        view.setAlpha(z ? this.ae : this.af);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void v() {
        ofz ofzVar = this.f;
        boolean z = true;
        if (!ofzVar.F(1) && !ofzVar.F(0)) {
            z = false;
        }
        u(z, this.v);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(vo voVar, View view) {
        this.O.al(voVar);
        l();
        this.K = false;
        PopupWindow popupWindow = this.j;
        popupWindow.dismiss();
        this.K = true;
        int width = getWidth() - popupWindow.getWidth();
        int i = -popupWindow.getHeight();
        int i2 = this.k;
        popupWindow.showAsDropDown(view, width - i2, i - i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b() {
        ohe oheVar = this.a;
        int i = oheVar.s;
        if (i == 3 || i == 2) {
            return;
        }
        oheVar.h();
        if (!oheVar.v) {
            oheVar.e();
        } else if (oheVar.s == 1) {
            oheVar.f();
        } else {
            oheVar.d();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(mcg mcgVar, long j) {
        if (mcgVar.m(5)) {
            ((mae) mcgVar).s(j);
        }
        j();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:10:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(mcg mcgVar) throws Resources.NotFoundException {
        boolean z;
        mee.c(Looper.myLooper() == Looper.getMainLooper());
        if (mcgVar != null) {
            z = ((mrn) mcgVar).k == Looper.getMainLooper();
        }
        mee.a(z);
        mcg mcgVar2 = this.F;
        if (mcgVar2 == mcgVar) {
            return;
        }
        if (mcgVar2 != null) {
            mcgVar2.P(this.N);
        }
        this.F = mcgVar;
        if (mcgVar != null) {
            mcgVar.M(this.N);
        }
        e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return p(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void e() throws Resources.NotFoundException {
        h();
        g();
        k();
        m();
        o();
        i();
        n();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(ImageView imageView, boolean z) {
        if (imageView == null) {
            return;
        }
        if (z) {
            imageView.setImageDrawable(this.ai);
            imageView.setContentDescription(this.ak);
        } else {
            imageView.setImageDrawable(this.aj);
            imageView.setContentDescription(this.al);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g() {
        boolean zM;
        boolean zM2;
        boolean zM3;
        boolean zM4;
        boolean zM5;
        if (r() && this.am) {
            mcg mcgVar = this.F;
            if (mcgVar != null) {
                zM2 = mcgVar.m(5);
                zM3 = mcgVar.m(7);
                zM4 = mcgVar.m(11);
                zM5 = mcgVar.m(12);
                zM = mcgVar.m(9);
            } else {
                zM = false;
                zM2 = false;
                zM3 = false;
                zM4 = false;
                zM5 = false;
            }
            if (zM4) {
                mcg mcgVar2 = this.F;
                long jB = mcgVar2 != null ? mcgVar2.B() : 5000L;
                TextView textView = this.Q;
                int i = (int) (jB / 1000);
                if (textView != null) {
                    textView.setText(String.valueOf(i));
                }
                View view = this.p;
                if (view != null) {
                    view.setContentDescription(this.M.getQuantityString(R.plurals.exo_controls_rewind_by_amount_description, i, Integer.valueOf(i)));
                }
            }
            if (zM5) {
                mcg mcgVar3 = this.F;
                long jC = mcgVar3 != null ? mcgVar3.C() : 15000L;
                TextView textView2 = this.P;
                int i2 = (int) (jC / 1000);
                if (textView2 != null) {
                    textView2.setText(String.valueOf(i2));
                }
                View view2 = this.o;
                if (view2 != null) {
                    view2.setContentDescription(this.M.getQuantityString(R.plurals.exo_controls_fastforward_by_amount_description, i2, Integer.valueOf(i2)));
                }
            }
            u(zM3, this.l);
            u(zM4, this.p);
            u(zM5, this.o);
            u(zM, this.m);
            ohq ohqVar = this.T;
            if (ohqVar != null) {
                ohqVar.setEnabled(zM2);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h() {
        ImageView imageView;
        if (r() && this.am && (imageView = this.n) != null) {
            boolean zAe = mgb.ae(this.F, this.H);
            Drawable drawable = zAe ? this.aa : this.ab;
            boolean z = true;
            int i = true != zAe ? R.string.exo_controls_pause_description : R.string.exo_controls_play_description;
            imageView.setImageDrawable(drawable);
            imageView.setContentDescription(this.M.getString(i));
            mcg mcgVar = this.F;
            if (mcgVar == null || !mcgVar.m(1) || (mcgVar.m(17) && mcgVar.H().q())) {
                z = false;
            }
            u(z, imageView);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i() {
        mcg mcgVar = this.F;
        if (mcgVar == null) {
            return;
        }
        ofw ofwVar = this.g;
        float f = mcgVar.F().b;
        float f2 = Float.MAX_VALUE;
        int i = 0;
        int i2 = 0;
        while (true) {
            float[] fArr = ofwVar.d;
            int length = fArr.length;
            if (i >= 7) {
                ofwVar.e = i2;
                this.f.l(0, ofwVar.a[i2]);
                v();
                return;
            } else {
                float fAbs = Math.abs(f - fArr[i]);
                if (fAbs < f2) {
                    f2 = fAbs;
                }
                if (fAbs < f2) {
                    i2 = i;
                }
                i++;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void j() {
        long jW;
        if (r() && this.am) {
            mcg mcgVar = this.F;
            long jX = 0;
            if (mcgVar == null || !mcgVar.m(16)) {
                jW = 0;
            } else {
                jX = this.as + mcgVar.x();
                jW = this.as + mcgVar.w();
            }
            TextView textView = this.y;
            if (textView != null && !this.I) {
                textView.setText(mgb.L(this.z, this.A, jX));
            }
            ohq ohqVar = this.T;
            if (ohqVar != null) {
                ohqVar.g(jX);
                ohqVar.e(jW);
            }
            Runnable runnable = this.W;
            removeCallbacks(runnable);
            int iT = mcgVar == null ? 1 : mcgVar.t();
            if (mcgVar != null && mcgVar.q()) {
                long jMin = Math.min(ohqVar != null ? ohqVar.a() : 1000L, 1000 - (jX % 1000));
                float f = mcgVar.F().b;
                postDelayed(runnable, mgb.s(f > 0.0f ? (long) (jMin / f) : 1000L, this.an, 1000L));
            } else {
                if (iT == 4 || iT == 1) {
                    return;
                }
                postDelayed(runnable, 1000L);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void k() {
        ImageView imageView;
        if (r() && this.am && (imageView = this.q) != null) {
            u(false, imageView);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void l() {
        RecyclerView recyclerView = this.O;
        recyclerView.measure(0, 0);
        int i = this.k;
        int i2 = i + i;
        int iMin = Math.min(recyclerView.getMeasuredWidth(), getWidth() - i2);
        PopupWindow popupWindow = this.j;
        popupWindow.setWidth(iMin);
        popupWindow.setHeight(Math.min(getHeight() - i2, recyclerView.getMeasuredHeight()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void m() {
        ImageView imageView;
        if (r() && this.am && (imageView = this.r) != null) {
            mcg mcgVar = this.F;
            if (!this.a.m(imageView)) {
                u(false, imageView);
                return;
            }
            if (mcgVar == null || !mcgVar.m(14)) {
                u(false, imageView);
                imageView.setImageDrawable(this.ad);
                imageView.setContentDescription(this.ah);
            } else {
                u(true, imageView);
                imageView.setImageDrawable(mcgVar.X() ? this.ac : this.ad);
                imageView.setContentDescription(mcgVar.X() ? this.ag : this.ah);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void n() {
        mcg mcgVar = this.F;
        if (mcgVar == null) {
            return;
        }
        long jW = 0;
        this.as = 0L;
        mcl mclVarH = mcgVar.m(17) ? mcgVar.H() : mcl.a;
        if (!mclVarH.q()) {
            int iAE = mcgVar.aE();
            int i = iAE;
            while (true) {
                if (i > iAE) {
                    break;
                }
                if (i == iAE) {
                    this.as = mgb.B(jW);
                }
                mck mckVar = this.V;
                mclVarH.p(i, mckVar);
                if (mckVar.m == -9223372036854775807L) {
                    mee.c(true);
                    break;
                }
                for (int i2 = mckVar.n; i2 <= mckVar.o; i2++) {
                    mcj mcjVar = this.U;
                    mclVarH.n(i2, mcjVar);
                    mcjVar.j();
                    mcjVar.m();
                }
                jW += mckVar.m;
                i++;
            }
        } else if (mcgVar.m(16)) {
            long jC = mcgVar.c();
            if (jC != -9223372036854775807L) {
                jW = mgb.w(jC);
            }
        }
        TextView textView = this.S;
        long jB = mgb.B(jW);
        if (textView != null) {
            textView.setText(mgb.L(this.z, this.A, jB));
        }
        ohq ohqVar = this.T;
        if (ohqVar != null) {
            ohqVar.f(jB);
            long[] jArr = this.aq;
            int length = jArr.length;
            long[] jArr2 = this.ao;
            if (jArr2.length < 0) {
                this.ao = Arrays.copyOf(jArr2, 0);
                this.ap = Arrays.copyOf(this.ap, 0);
            }
            System.arraycopy(jArr, 0, this.ao, 0, 0);
            System.arraycopy(this.ar, 0, this.ap, 0, 0);
            ohqVar.d(this.ao, this.ap, 0);
        }
        j();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r7v5, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    public final void o() throws Resources.NotFoundException {
        ogc ogcVar = this.h;
        ogcVar.I();
        oft oftVar = this.i;
        oftVar.I();
        mcg mcgVar = this.F;
        if (mcgVar != null && mcgVar.m(30) && this.F.m(29)) {
            mcs mcsVarJ = this.F.J();
            ekgb ekgbVarS = s(mcsVarJ, 1);
            oftVar.d = ekgbVarS;
            ogh oghVar = oftVar.a;
            mcg mcgVar2 = oghVar.F;
            mee.f(mcgVar2);
            mcq mcqVarI = mcgVar2.I();
            if (!ekgbVarS.isEmpty()) {
                if (oftVar.G(mcqVarI)) {
                    int i = 0;
                    while (true) {
                        if (i >= ((ekoe) ekgbVarS).c) {
                            break;
                        }
                        ogd ogdVar = (ogd) ekgbVarS.get(i);
                        if (ogdVar.a()) {
                            oghVar.f.l(1, ogdVar.c);
                            break;
                        }
                        i++;
                    }
                } else {
                    oghVar.f.l(1, oghVar.getResources().getString(R.string.exo_track_selection_auto));
                }
            } else {
                oghVar.f.l(1, oghVar.getResources().getString(R.string.exo_track_selection_none));
            }
            if (this.a.m(this.s)) {
                ogcVar.G(s(mcsVarJ, 3));
            } else {
                int i2 = ekgb.d;
                ogcVar.G(ekoe.a);
            }
        }
        u(ogcVar.a() > 0, this.s);
        v();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() throws Resources.NotFoundException {
        super.onAttachedToWindow();
        ohe oheVar = this.a;
        oheVar.a.addOnLayoutChangeListener(oheVar.q);
        this.am = true;
        if (q()) {
            oheVar.i();
        }
        e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ohe oheVar = this.a;
        oheVar.a.removeOnLayoutChangeListener(oheVar.q);
        this.am = false;
        removeCallbacks(this.W);
        oheVar.h();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        View view = this.a.b;
        if (view != null) {
            view.layout(0, 0, i3 - i, i4 - i2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean p(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        mcg mcgVar = this.F;
        if (mcgVar == null) {
            return false;
        }
        int i = 89;
        if (keyCode != 90 && keyCode != 89 && keyCode != 85 && keyCode != 79 && keyCode != 126 && keyCode != 127 && keyCode != 87) {
            if (keyCode != 88) {
                return false;
            }
            keyCode = 88;
        }
        if (keyEvent.getAction() != 0) {
            return true;
        }
        if (keyCode == 90) {
            if (mcgVar.t() == 4 || !mcgVar.m(12)) {
                return true;
            }
            mcgVar.g();
            return true;
        }
        if (keyCode != 89) {
            i = keyCode;
        } else if (mcgVar.m(11)) {
            mcgVar.f();
            return true;
        }
        if (keyEvent.getRepeatCount() != 0) {
            return true;
        }
        if (i == 79 || i == 85) {
            mgb.am(mcgVar, this.H);
            return true;
        }
        if (i == 87) {
            if (!mcgVar.m(9)) {
                return true;
            }
            mcgVar.i();
            return true;
        }
        if (i == 88) {
            if (!mcgVar.m(7)) {
                return true;
            }
            mcgVar.j();
            return true;
        }
        if (i == 126) {
            mgb.aq(mcgVar);
            return true;
        }
        if (i != 127) {
            return true;
        }
        mgb.ap(mcgVar);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean q() {
        ohe oheVar = this.a;
        return oheVar.s == 0 && oheVar.a.r();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean r() {
        return getVisibility() == 0;
    }
}
