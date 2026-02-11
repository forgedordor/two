package defpackage;

import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cwml {
    public final TextView a;
    public final TextView b;
    public boolean c;
    public boolean d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    private final TextView n;

    @Deprecated
    private final ImageView o;
    private final ImageView p;
    private final ImageView q;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cwml(TextView textView, ImageView imageView, TextView textView2, ImageView imageView2, TextView textView3, ImageView imageView3) {
        this.n = textView;
        this.o = imageView;
        this.a = textView2;
        this.p = imageView2;
        this.b = textView3;
        this.q = imageView3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int f(int i) {
        return ((this.c ? this.a.getMeasuredHeight() : this.h) - i) / 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void g(int i) {
        if (this.c) {
            if (this.d || this.f + i > this.e) {
                this.d = true;
                this.f = this.j;
                this.g += this.h;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a() {
        ImageView imageView = this.o;
        if (imageView.getVisibility() == 8) {
            return;
        }
        int measuredWidth = imageView.getMeasuredWidth();
        int measuredHeight = imageView.getMeasuredHeight();
        int i = this.i - measuredHeight;
        if (this.c && this.p.getVisibility() == 8 && (this.d || this.f + measuredWidth > this.e)) {
            this.d = true;
            this.f = this.j;
            this.g += this.h;
        }
        int i2 = this.f;
        int i3 = this.g;
        imageView.layout(i2, i3 + i, i2 + measuredWidth, i3 + measuredHeight + i);
        this.f += measuredWidth;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b() {
        ImageView imageView = this.p;
        if (imageView.getVisibility() == 8) {
            return;
        }
        int measuredWidth = imageView.getMeasuredWidth();
        int measuredHeight = imageView.getMeasuredHeight();
        g(measuredWidth);
        int iF = f(measuredHeight);
        int i = this.f;
        int i2 = this.g;
        imageView.layout(i, i2 + iF, i + measuredWidth, i2 + measuredHeight + iF);
        this.f += measuredWidth;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c() {
        int i;
        TextView textView = this.n;
        if (textView.getVisibility() == 8) {
            return;
        }
        int measuredWidth = textView.getMeasuredWidth();
        int measuredHeight = textView.getMeasuredHeight();
        if (!this.d) {
            i = this.f;
            if (i + measuredWidth > this.e) {
                this.d = true;
                i = this.j;
                this.f = i;
                this.g += this.h;
            }
        }
        int i2 = this.g;
        textView.layout(i, i2, i + measuredWidth, i2 + measuredHeight);
        this.f += measuredWidth;
        if (this.c) {
            textView.setPadding(this.j, this.k, this.m, this.l);
            this.h = Math.max(measuredHeight, this.h);
            this.i = textView.getBaseline();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d() {
        ImageView imageView = this.q;
        if (imageView.getVisibility() == 8) {
            return;
        }
        ImageView imageView2 = this.p;
        int measuredWidth = imageView.getMeasuredWidth();
        int measuredHeight = imageView.getMeasuredHeight();
        if (imageView2.getVisibility() == 8) {
            g(measuredWidth);
        }
        int iF = f(measuredHeight);
        int i = this.f;
        int i2 = this.g;
        imageView.layout(i, i2 + iF, i + measuredWidth, i2 + measuredHeight + iF);
        this.f += measuredWidth;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e() {
        TextView textView = this.a;
        if (textView.getVisibility() == 8) {
            return;
        }
        ImageView imageView = this.q;
        int measuredWidth = textView.getMeasuredWidth();
        int measuredHeight = textView.getMeasuredHeight();
        if (imageView.getVisibility() == 8 && ((this.c && this.o.getVisibility() == 8 && this.p.getVisibility() == 8 && (this.d || this.f + measuredWidth > this.e)) || (!this.c && (this.d || this.f + measuredWidth > this.e)))) {
            this.d = true;
            this.f = this.j;
            this.g += this.h;
        }
        int i = this.f;
        int i2 = this.g;
        textView.layout(i, i2, i + measuredWidth, i2 + measuredHeight);
        this.f += measuredWidth;
        if (this.c) {
            return;
        }
        this.h = measuredHeight;
        this.i = textView.getBaseline();
    }
}
