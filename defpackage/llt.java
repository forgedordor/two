package defpackage;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

/* compiled from: PG */
/* loaded from: classes.dex */
final class llt extends fcyz implements fdap {
    Object a;
    int b;
    final /* synthetic */ llu c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public llt(llu lluVar, fcxy fcxyVar) {
        super(1, fcxyVar);
        this.c = lluVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:54:0x0006 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:8:0x0010 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0030, code lost:
    
        if (r6 == r0) goto L36;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Exception {
        ?? r0;
        FileInputStream fileInputStream;
        fcyl fcylVar = fcyl.a;
        ?? r1 = this.b;
        try {
            try {
                try {
                } catch (Exception e) {
                    if (e instanceof FileNotFoundException) {
                        throw llq.a(this.c.a.getParent(), e);
                    }
                    throw e;
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    fczl.a(r1, th);
                    throw th2;
                }
            }
        } catch (FileNotFoundException unused) {
            llu lluVar = this.c;
            File file = lluVar.a;
            if (!file.exists()) {
                return this.c.b.a;
            }
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                lmj lmjVar = lluVar.b;
                this.a = fileInputStream2;
                this.b = 2;
                obj = lmjVar.a(fileInputStream2);
                if (obj != fcylVar) {
                    fileInputStream = fileInputStream2;
                }
                return fcylVar;
            } catch (Throwable th3) {
                th = th3;
                r0 = fileInputStream2;
                try {
                    throw th;
                } catch (Throwable th4) {
                    fczl.a(r0, th);
                    throw th4;
                }
            }
        }
        if (r1 == 0) {
            fctl.b(obj);
            llu lluVar2 = this.c;
            FileInputStream fileInputStream3 = new FileInputStream(lluVar2.a);
            lmj lmjVar2 = lluVar2.b;
            this.a = fileInputStream3;
            this.b = 1;
            obj = lmjVar2.a(fileInputStream3);
            r1 = fileInputStream3;
        } else {
            if (r1 != 1) {
                r0 = this.a;
                try {
                    fctl.b(obj);
                    fileInputStream = r0;
                    fczl.a(fileInputStream, null);
                    return obj;
                } catch (Throwable th5) {
                    th = th5;
                    throw th;
                }
            }
            Object obj2 = this.a;
            fctl.b(obj);
            r1 = obj2;
        }
        fczl.a(r1, null);
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return new llt(this.c, (fcxy) obj).b(fctx.a);
    }
}
