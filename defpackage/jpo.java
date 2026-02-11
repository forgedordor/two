package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.provider.Settings;

/* compiled from: PG */
/* loaded from: classes.dex */
final class jpo extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ ContentResolver c;
    final /* synthetic */ Uri d;
    final /* synthetic */ jpp e;
    final /* synthetic */ fdoa f;
    final /* synthetic */ Context g;
    private /* synthetic */ Object h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jpo(ContentResolver contentResolver, Uri uri, jpp jppVar, fdoa fdoaVar, Context context, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = contentResolver;
        this.d = uri;
        this.e = jppVar;
        this.f = fdoaVar;
        this.g = context;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((jpo) c((fdpm) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v6, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r1v7, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0049 A[Catch: all -> 0x0077, TRY_LEAVE, TryCatch #0 {all -> 0x0077, blocks: (B:6:0x000f, B:13:0x0035, B:15:0x0041, B:17:0x0049, B:9:0x0019, B:12:0x002f), top: B:27:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x006a -> B:13:0x0035). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdpm fdpmVar;
        fdoc fdocVar;
        fdoc fdocVarR;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        try {
            if (i == 0) {
                fctl.b(obj);
                fdpmVar = (fdpm) this.h;
                this.c.registerContentObserver(this.d, false, this.e);
                fdocVarR = this.f.r();
            } else {
                if (i == 1) {
                    Object obj2 = this.a;
                    fdpmVar = (fdpm) this.h;
                    fctl.b(obj);
                    fdocVar = obj2;
                    if (((Boolean) obj).booleanValue()) {
                        this.c.unregisterContentObserver(this.e);
                        return fctx.a;
                    }
                    fdocVar.b();
                    Float f = new Float(Settings.Global.getFloat(this.g.getContentResolver(), "animator_duration_scale", 1.0f));
                    this.h = fdpmVar;
                    this.a = fdocVar;
                    this.b = 2;
                    fdocVarR = fdocVar;
                    if (fdpmVar.fO(f, this) != fcylVar) {
                    }
                    return fcylVar;
                }
                Object obj3 = this.a;
                fdpmVar = (fdpm) this.h;
                fctl.b(obj);
                fdocVarR = obj3;
            }
            this.h = fdpmVar;
            this.a = fdocVarR;
            this.b = 1;
            obj = fdocVarR.a(this);
            fdocVar = fdocVarR;
            if (obj != fcylVar) {
                if (((Boolean) obj).booleanValue()) {
                }
            }
            return fcylVar;
        } catch (Throwable th) {
            this.c.unregisterContentObserver(this.e);
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        jpo jpoVar = new jpo(this.c, this.d, this.e, this.f, this.g, fcxyVar);
        jpoVar.h = obj;
        return jpoVar;
    }
}
