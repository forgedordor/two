package defpackage;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bxfz extends bxgh {
    public static final cqce a = cqce.g("Bugle", "DecodedImageResource");
    public boolean b;
    public final cqsu c;
    private Bitmap j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bxfz(String str, Bitmap bitmap, int i, cogw cogwVar, cqsu cqsuVar) {
        super(str, i, cogwVar);
        this.b = true;
        this.j = bitmap;
        this.c = cqsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bxgz
    public final int a() {
        o();
        try {
            cqaz.l(this.j);
            return this.j.getAllocationByteCount();
        } finally {
            r();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bxgz
    protected final void b() {
        o();
        try {
            Bitmap bitmap = this.j;
            if (bitmap != null) {
                bitmap.recycle();
                this.j = null;
            }
        } finally {
            r();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bxgh
    public final int c() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bxgh
    public final Bitmap d() {
        o();
        try {
            return this.j;
        } finally {
            r();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0021, code lost:
    
        throw r0;
     */
    @Override // defpackage.bxgh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bitmap e() {
        o();
        try {
            o();
            cqaz.a(1, this.f);
            r();
            Bitmap bitmap = this.j;
            this.j = null;
            return bitmap;
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bxgh
    public final Drawable f(Resources resources) {
        o();
        try {
            int i = this.d;
            Bitmap bitmap = this.j;
            bitmap.getClass();
            return (i == 1 || i == 0) ? new BitmapDrawable(resources, bitmap) : new cssv(i, resources, bitmap);
        } finally {
            r();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bxgz
    public final bxgk g(bxgk bxgkVar) {
        cqaz.f(false);
        Bitmap bitmapD = d();
        bitmapD.getClass();
        if (bitmapD.hasAlpha()) {
            return null;
        }
        return new bxfy(this, bxgkVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bxgz
    public final boolean h() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bxgh
    public final boolean i() {
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bxgh
    public final byte[] j() {
        byte[] bArrM;
        o();
        try {
            try {
                bArrM = this.c.m(this.j, 100);
            } catch (Exception e) {
                a.o("Error trying to get the bitmap bytes.", e);
                bArrM = null;
            }
            return bArrM;
        } finally {
            r();
        }
    }
}
