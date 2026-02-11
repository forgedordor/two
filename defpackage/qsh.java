package defpackage;

import android.content.Context;
import android.graphics.Typeface;

/* compiled from: PG */
/* loaded from: classes.dex */
final class qsh extends fcyz implements fdat {
    final /* synthetic */ qnm a;
    final /* synthetic */ Context b;
    final /* synthetic */ String c;
    final /* synthetic */ String d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qsh(qnm qnmVar, Context context, String str, String str2, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.a = qnmVar;
        this.b = context;
        this.c = str;
        this.d = str2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((qsh) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:13:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006a A[Catch: Exception -> 0x0071, TryCatch #1 {Exception -> 0x0071, blocks: (B:7:0x0040, B:16:0x0063, B:20:0x006e, B:19:0x006a), top: B:28:0x0040 }] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fctl.b(obj);
        for (qsr qsrVar : this.a.d.values()) {
            Context context = this.b;
            qsrVar.getClass();
            try {
                Typeface typefaceCreateFromAsset = Typeface.createFromAsset(context.getAssets(), this.c + qsrVar.a + this.d);
                try {
                    typefaceCreateFromAsset.getClass();
                    String str = qsrVar.c;
                    str.getClass();
                    boolean zG = fdgn.G(str, "Italic", false);
                    boolean zG2 = fdgn.G(str, "Bold", false);
                    int i = 0;
                    if (!zG) {
                        if (!zG) {
                            i = 2;
                        } else if (zG2) {
                            i = 1;
                        }
                        if (typefaceCreateFromAsset.getStyle() != i) {
                            typefaceCreateFromAsset = Typeface.create(typefaceCreateFromAsset, i);
                        }
                        qsrVar.d = typefaceCreateFromAsset;
                    } else if (zG2) {
                        i = 3;
                        if (typefaceCreateFromAsset.getStyle() != i) {
                        }
                        qsrVar.d = typefaceCreateFromAsset;
                    } else {
                        zG2 = false;
                        if (!zG) {
                        }
                        if (typefaceCreateFromAsset.getStyle() != i) {
                        }
                        qsrVar.d = typefaceCreateFromAsset;
                    }
                } catch (Exception unused) {
                    int i2 = qws.a;
                }
            } catch (Exception unused2) {
                int i3 = qws.a;
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new qsh(this.a, this.b, this.c, this.d, fcxyVar);
    }
}
