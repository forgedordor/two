package androidx.media3.ui;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import defpackage.maw;
import defpackage.mcg;
import defpackage.mde;
import defpackage.mee;
import defpackage.mgb;
import defpackage.mrn;
import defpackage.ofm;
import defpackage.ofn;
import defpackage.ofo;
import defpackage.ohj;
import java.util.Iterator;

/* compiled from: PG */
@Deprecated
/* loaded from: classes.dex */
public class LegacyPlayerView extends FrameLayout {
    public final ofo a;
    public final AspectRatioFrameLayout b;
    public final View c;
    public final View d;
    public final SubtitleView e;
    public final ofn f;
    public mcg g;
    public boolean h;
    public ofm i;
    public boolean j;
    private final boolean k;
    private final ImageView l;
    private final View m;
    private final TextView n;
    private boolean o;
    private Drawable p;
    private int q;
    private boolean r;
    private int s;
    private boolean t;
    private boolean u;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public LegacyPlayerView(Context context) {
        this(context, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected static final void m(AspectRatioFrameLayout aspectRatioFrameLayout, float f) {
        if (aspectRatioFrameLayout != null) {
            aspectRatioFrameLayout.a(f);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void n() {
        View view = this.c;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void o() {
        ImageView imageView = this.l;
        if (imageView != null) {
            imageView.setImageResource(R.color.transparent);
            imageView.setVisibility(4);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void p(boolean z) {
        if (l()) {
            ofn ofnVar = this.f;
            ofnVar.q = z ? 0 : this.s;
            if (ofnVar.n()) {
                ofnVar.c();
            }
            if (!ofnVar.n()) {
                ofnVar.setVisibility(0);
                Iterator it = ofnVar.b.iterator();
                while (it.hasNext()) {
                    ((ofm) it.next()).E(ofnVar.getVisibility());
                }
                ofnVar.f();
                ofnVar.e();
                ofnVar.d();
            }
            ofnVar.c();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean q(Drawable drawable) {
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                m(this.b, intrinsicWidth / intrinsicHeight);
                ImageView imageView = this.l;
                imageView.setImageDrawable(drawable);
                imageView.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean r() {
        mcg mcgVar = this.g;
        if (mcgVar == null) {
            return true;
        }
        int iT = mcgVar.t();
        if (this.t) {
            return iT == 1 || iT == 4 || !this.g.W();
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a() {
        ofn ofnVar = this.f;
        if (ofnVar != null) {
            ofnVar.b();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(boolean z) {
        if (!(k() && this.j) && l()) {
            ofn ofnVar = this.f;
            boolean z2 = true;
            boolean z3 = false;
            if (ofnVar.n() && ofnVar.q <= 0) {
                z3 = true;
            }
            boolean zR = r();
            if (z || z3) {
                z2 = zR;
            } else if (!zR) {
                return;
            }
            p(z2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(int i) {
        ofn ofnVar = this.f;
        mee.g(ofnVar);
        this.s = i;
        if (ofnVar.n()) {
            p(r());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d() {
        if (!l() || this.g == null) {
            return;
        }
        ofn ofnVar = this.f;
        if (!ofnVar.n()) {
            b(true);
        } else if (this.u) {
            ofnVar.b();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        mcg mcgVar = this.g;
        if (mcgVar != null && mcgVar.Y()) {
            return super.dispatchKeyEvent(keyEvent);
        }
        int keyCode = keyEvent.getKeyCode();
        boolean z = keyCode == 19 || keyCode == 270 || keyCode == 22 || keyCode == 271 || keyCode == 20 || keyCode == 269 || keyCode == 21 || keyCode == 268 || keyCode == 23;
        if (z && l() && !this.f.n()) {
            b(true);
            return true;
        }
        if ((l() && this.f.m(keyEvent)) || super.dispatchKeyEvent(keyEvent)) {
            b(true);
            return true;
        }
        if (!z || !l()) {
            return false;
        }
        b(true);
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e() {
        mcg mcgVar = this.g;
        mde mdeVarK = mcgVar != null ? ((maw) mcgVar).a.K() : mde.a;
        int i = mdeVarK.b;
        int i2 = mdeVarK.c;
        m(this.b, true != this.k ? (i2 == 0 || i == 0) ? 0.0f : (i * mdeVarK.d) / i2 : 0.0f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f() {
        int i;
        View view = this.m;
        if (view != null) {
            mcg mcgVar = this.g;
            if (mcgVar == null || mcgVar.t() != 2) {
                i = 8;
            } else {
                int i2 = this.q;
                i = 0;
                if (i2 != 2 && (i2 != 1 || !this.g.W())) {
                }
            }
            view.setVisibility(i);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g() {
        ofn ofnVar = this.f;
        if (ofnVar == null || !this.h) {
            setContentDescription(null);
        } else if (ofnVar.getVisibility() == 0) {
            setContentDescription(this.u ? getResources().getString(com.google.android.apps.messaging.R.string.exo_controls_hide) : null);
        } else {
            setContentDescription(getResources().getString(com.google.android.apps.messaging.R.string.exo_controls_show));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h() {
        if (k() && this.j) {
            a();
        } else {
            b(false);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i() {
        TextView textView = this.n;
        if (textView != null) {
            mcg mcgVar = this.g;
            if (mcgVar != null) {
                ((mrn) ((maw) mcgVar).a).ad();
            }
            textView.setVisibility(8);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void j(boolean z) {
        mcg mcgVar = this.g;
        if (mcgVar == null || !mcgVar.m(30) || mcgVar.J().a()) {
            if (this.r) {
                return;
            }
            o();
            n();
            return;
        }
        if (z && !this.r) {
            n();
        }
        if (mcgVar.J().b(2)) {
            o();
            return;
        }
        n();
        if (this.o) {
            mee.g(this.l);
            byte[] bArr = ((maw) mcgVar).a.E().g;
            if (bArr != null) {
                if (q(new BitmapDrawable(getResources(), BitmapFactory.decodeByteArray(bArr, 0, bArr.length)))) {
                    return;
                }
            }
            if (q(this.p)) {
                return;
            }
        }
        o();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean k() {
        mcg mcgVar = this.g;
        return mcgVar != null && mcgVar.Y() && this.g.W();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean l() {
        if (!this.h) {
            return false;
        }
        mee.g(this.f);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final boolean onTrackballEvent(MotionEvent motionEvent) {
        if (!l() || this.g == null) {
            return false;
        }
        b(true);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final boolean performClick() {
        d();
        return super.performClick();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        View view = this.d;
        if (view instanceof SurfaceView) {
            view.setVisibility(i);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public LegacyPlayerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v15, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r4v16, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r4v31, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r6v3, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r6v4, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r6v5, resolved type: boolean */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:71:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0263  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public LegacyPlayerView(Context context, AttributeSet attributeSet, int i) {
        boolean z;
        int i2;
        boolean z2;
        boolean z3;
        int i3;
        int i4;
        boolean z4;
        int color;
        boolean zHasValue;
        boolean z5;
        int resourceId;
        int i5;
        boolean z6;
        ofn ofnVar;
        ofn ofnVar2;
        boolean z7;
        super(context, attributeSet, i);
        ofo ofoVar = new ofo(this);
        this.a = ofoVar;
        if (isInEditMode()) {
            this.b = null;
            this.c = null;
            this.d = null;
            this.k = false;
            this.l = null;
            this.e = null;
            this.m = null;
            this.n = null;
            this.f = null;
            ImageView imageView = new ImageView(context);
            Resources resources = getResources();
            imageView.setImageDrawable(mgb.C(context, resources, com.google.android.apps.messaging.R.drawable.exo_edit_mode_logo));
            imageView.setBackgroundColor(resources.getColor(com.google.android.apps.messaging.R.color.exo_edit_mode_background_color, null));
            addView(imageView);
            return;
        }
        int resourceId2 = com.google.android.apps.messaging.R.layout.exo_legacy_player_view;
        int i6 = 5000;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, ohj.d, i, 0);
            try {
                zHasValue = typedArrayObtainStyledAttributes.hasValue(23);
                color = typedArrayObtainStyledAttributes.getColor(23, 0);
                resourceId2 = typedArrayObtainStyledAttributes.getResourceId(12, com.google.android.apps.messaging.R.layout.exo_legacy_player_view);
                z5 = typedArrayObtainStyledAttributes.getBoolean(28, true);
                resourceId = typedArrayObtainStyledAttributes.getResourceId(6, 0);
                boolean z8 = typedArrayObtainStyledAttributes.getBoolean(29, true);
                int i7 = typedArrayObtainStyledAttributes.getInt(24, 1);
                i3 = typedArrayObtainStyledAttributes.getInt(14, 0);
                i6 = typedArrayObtainStyledAttributes.getInt(22, 5000);
                boolean z9 = typedArrayObtainStyledAttributes.getBoolean(8, true);
                boolean z10 = typedArrayObtainStyledAttributes.getBoolean(2, true);
                int integer = typedArrayObtainStyledAttributes.getInteger(20, 0);
                this.r = typedArrayObtainStyledAttributes.getBoolean(9, this.r);
                boolean z11 = typedArrayObtainStyledAttributes.getBoolean(7, true);
                typedArrayObtainStyledAttributes.recycle();
                i4 = integer;
                z4 = z9;
                z3 = z11;
                i2 = i7;
                z = z8;
                z2 = z10;
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            z = true;
            i2 = 1;
            z2 = true;
            z3 = true;
            i3 = 0;
            i4 = 0;
            z4 = true;
            color = 0;
            zHasValue = false;
            z5 = true;
            resourceId = 0;
        }
        int i8 = i6;
        LayoutInflater.from(context).inflate(resourceId2, this);
        setDescendantFocusability(262144);
        AspectRatioFrameLayout aspectRatioFrameLayout = (AspectRatioFrameLayout) findViewById(com.google.android.apps.messaging.R.id.exo_content_frame);
        this.b = aspectRatioFrameLayout;
        if (aspectRatioFrameLayout != null) {
            aspectRatioFrameLayout.b(i3);
        }
        View viewFindViewById = findViewById(com.google.android.apps.messaging.R.id.exo_shutter);
        this.c = viewFindViewById;
        if (viewFindViewById != null && zHasValue) {
            viewFindViewById.setBackgroundColor(color);
        }
        if (aspectRatioFrameLayout != null && i2 != 0) {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (i2 == 2) {
                this.d = new TextureView(context);
            } else if (i2 == 3) {
                try {
                    this.d = (View) Class.forName("nmo").getConstructor(Context.class).newInstance(context);
                    z6 = true;
                    this.d.setLayoutParams(layoutParams);
                    this.d.setOnClickListener(ofoVar);
                    i5 = 0;
                    this.d.setClickable(false);
                    aspectRatioFrameLayout.addView(this.d, 0);
                } catch (Exception e) {
                    throw new IllegalStateException("spherical_gl_surface_view requires an ExoPlayer dependency", e);
                }
            } else if (i2 != 4) {
                this.d = new SurfaceView(context);
            } else {
                try {
                    this.d = (View) Class.forName("nky").getConstructor(Context.class).newInstance(context);
                } catch (Exception e2) {
                    throw new IllegalStateException("video_decoder_gl_surface_view requires an ExoPlayer dependency", e2);
                }
            }
            z6 = false;
            this.d.setLayoutParams(layoutParams);
            this.d.setOnClickListener(ofoVar);
            i5 = 0;
            this.d.setClickable(false);
            aspectRatioFrameLayout.addView(this.d, 0);
        } else {
            i5 = 0;
            this.d = null;
            z6 = false;
        }
        this.k = z6;
        ImageView imageView2 = (ImageView) findViewById(com.google.android.apps.messaging.R.id.exo_artwork);
        this.l = imageView2;
        this.o = (!z5 || imageView2 == null) ? i5 : 1;
        if (resourceId != 0) {
            this.p = getContext().getDrawable(resourceId);
        }
        SubtitleView subtitleView = (SubtitleView) findViewById(com.google.android.apps.messaging.R.id.exo_subtitles);
        this.e = subtitleView;
        if (subtitleView != null) {
            subtitleView.b();
            subtitleView.c();
        }
        View viewFindViewById2 = findViewById(com.google.android.apps.messaging.R.id.exo_buffering);
        this.m = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
        this.q = i4;
        TextView textView = (TextView) findViewById(com.google.android.apps.messaging.R.id.exo_error_message);
        this.n = textView;
        if (textView != null) {
            textView.setVisibility(8);
        }
        ofn ofnVar3 = (ofn) findViewById(com.google.android.apps.messaging.R.id.exo_controller);
        View viewFindViewById3 = findViewById(com.google.android.apps.messaging.R.id.exo_controller_placeholder);
        if (ofnVar3 != null) {
            this.f = ofnVar3;
        } else if (viewFindViewById3 != null) {
            ofn ofnVar4 = new ofn(context, attributeSet);
            this.f = ofnVar4;
            ofnVar4.setId(com.google.android.apps.messaging.R.id.exo_controller);
            ofnVar4.setLayoutParams(viewFindViewById3.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) viewFindViewById3.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById3);
            viewGroup.removeView(viewFindViewById3);
            viewGroup.addView(ofnVar4, iIndexOfChild);
        } else {
            ofnVar = null;
            this.f = null;
            ofn ofnVar5 = this.f;
            this.s = ofnVar5 != null ? i5 : i8;
            this.u = z4;
            this.t = z2;
            this.j = z3;
            if (z) {
                ofnVar2 = ofnVar5;
            } else {
                if (ofnVar5 != null) {
                    ofnVar2 = ofnVar5;
                    z7 = 1;
                    this.h = z7;
                    if (ofnVar2 != null) {
                        ofnVar2.b();
                        this.f.a(ofoVar);
                    }
                    if (z) {
                        setClickable(true);
                    }
                    g();
                }
                ofnVar2 = ofnVar;
            }
            z7 = i5;
            this.h = z7;
            if (ofnVar2 != null) {
            }
            if (z) {
            }
            g();
        }
        ofnVar = null;
        ofn ofnVar52 = this.f;
        this.s = ofnVar52 != null ? i5 : i8;
        this.u = z4;
        this.t = z2;
        this.j = z3;
        if (z) {
        }
        z7 = i5;
        this.h = z7;
        if (ofnVar2 != null) {
        }
        if (z) {
        }
        g();
    }
}
