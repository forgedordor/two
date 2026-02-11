package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import java.io.File;
import java.io.FileInputStream;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dtjy extends fcyz implements fdat {
    final /* synthetic */ boolean a;
    final /* synthetic */ Context b;
    final /* synthetic */ ContentResolver c;
    final /* synthetic */ String d;
    final /* synthetic */ CancellationSignal e;
    final /* synthetic */ kam f;
    final /* synthetic */ fdlt g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dtjy(boolean z, Context context, ContentResolver contentResolver, String str, CancellationSignal cancellationSignal, kam kamVar, fdlt fdltVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.a = z;
        this.b = context;
        this.c = contentResolver;
        this.d = str;
        this.e = cancellationSignal;
        this.f = kamVar;
        this.g = fdltVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dtjy) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:28:0x00cc */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r5v4, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r5v5, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r5v6, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r5v7, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r5v8, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d7  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Typeface typefaceCreateFromFile;
        fctl.b(obj);
        try {
            int i = 1;
            if (this.a) {
                dtka dtkaVar = dtka.a;
                Context context = this.b;
                ContentResolver contentResolver = this.c;
                String str = this.d;
                CancellationSignal cancellationSignal = this.e;
                dtjo dtjoVarA = dtjn.a(contentResolver, "name=Google Sans Flex&weight=400", str, cancellationSignal);
                kam kamVar = this.f;
                dtju dtjuVar = (dtju) kamVar;
                dtjo dtjoVarA2 = dtjn.a(contentResolver, dtjuVar.h, str, cancellationSignal);
                FontFamily.Builder builderA = dtkb.a(context, dtjoVarA, dtjuVar, cancellationSignal);
                FontFamily fontFamilyBuild = builderA != null ? builderA.build() : null;
                FontFamily.Builder builderA2 = dtkb.a(context, dtjoVarA2, dtjuVar, cancellationSignal);
                FontFamily fontFamilyBuild2 = builderA2 != null ? builderA2.build() : null;
                fontFamilyBuild.getClass();
                Typeface.CustomFallbackBuilder customFallbackBuilder = new Typeface.CustomFallbackBuilder(fontFamilyBuild);
                int i2 = dtjuVar.d.i;
                int i3 = dtjuVar.e;
                Typeface.CustomFallbackBuilder style = customFallbackBuilder.setStyle(new FontStyle(i2, kbw.b(0, 1) ? 1 : 0));
                fontFamilyBuild2.getClass();
                Typeface typefaceBuild = style.addCustomFallback(fontFamilyBuild2).build();
                Paint paint = dtka.b;
                paint.setTypeface(typefaceBuild);
                paint.setFontVariationSettings(dtjt.a(kamVar.b, context));
                typefaceCreateFromFile = paint.getTypeface();
            } else {
                dtka dtkaVar2 = dtka.a;
                Context context2 = this.b;
                ContentResolver contentResolver2 = this.c;
                dtju dtjuVar2 = (dtju) this.f;
                String str2 = dtjuVar2.h;
                String str3 = this.d;
                CancellationSignal cancellationSignal2 = this.e;
                ParcelFileDescriptor parcelFileDescriptor = ebsv.e(context2, dtjn.a(contentResolver2, str2, str3, cancellationSignal2).a, cancellationSignal2, fdbq.f(context2.getPackageName(), "com.google.android.gms") ? ebsu.c : ebsu.a("com.google.android.gms")).getParcelFileDescriptor();
                try {
                    if (parcelFileDescriptor == null) {
                        throw new IllegalStateException("Unable to open file");
                    }
                    File fileC = dtka.c(parcelFileDescriptor);
                    if (fileC == null || !fileC.canRead()) {
                        FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptor.getFileDescriptor());
                        try {
                            context2.getClass();
                            File fileA = kzr.a(context2);
                            if (fileA == null) {
                                typefaceCreateFromFile = null;
                                fczl.a(fileInputStream, null);
                                fczl.a(parcelFileDescriptor, null);
                            } else {
                                try {
                                    if (kzr.c(fileA, fileInputStream)) {
                                        typefaceCreateFromFile = Typeface.createFromFile(fileA.getPath());
                                        fczl.a(fileInputStream, null);
                                        fczl.a(parcelFileDescriptor, null);
                                    } else {
                                        fileA.delete();
                                        typefaceCreateFromFile = null;
                                        fczl.a(fileInputStream, null);
                                        fczl.a(parcelFileDescriptor, null);
                                    }
                                } finally {
                                    fileA.delete();
                                }
                            }
                        } finally {
                        }
                    } else {
                        Typeface typefaceCreateFromFile2 = Typeface.createFromFile(fileC);
                        int i4 = dtjuVar2.e;
                        boolean zB = kbw.b(0, 1);
                        Object[] objArr = dtjuVar2.d.compareTo(kcc.h) >= 0;
                        if (!zB) {
                            if (!zB) {
                                i = 2;
                            } else if (objArr == false) {
                                i = 0;
                            }
                            typefaceCreateFromFile = Typeface.create(typefaceCreateFromFile2, i);
                            fczl.a(parcelFileDescriptor, null);
                        } else if (objArr == true) {
                            i = 3;
                            typefaceCreateFromFile = Typeface.create(typefaceCreateFromFile2, i);
                            fczl.a(parcelFileDescriptor, null);
                        } else {
                            objArr = false;
                            if (!zB) {
                            }
                            typefaceCreateFromFile = Typeface.create(typefaceCreateFromFile2, i);
                            fczl.a(parcelFileDescriptor, null);
                        }
                    }
                } finally {
                }
            }
            return typefaceCreateFromFile;
        } finally {
            this.g.t(null);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dtjy(this.a, this.b, this.c, this.d, this.e, this.f, this.g, fcxyVar);
    }
}
