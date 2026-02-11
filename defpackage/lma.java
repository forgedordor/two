package defpackage;

import j$.io.FileRetargetClass;
import j$.nio.file.Files;
import j$.nio.file.StandardCopyOption;
import java.io.File;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class lma implements lmx {
    private final File a;
    private final lmg b;
    private final fdae c;
    private final AtomicBoolean d = new AtomicBoolean(false);
    private final feav e = new feaz();
    private final lmj f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public lma(File file, lmj lmjVar, lmg lmgVar, fdae fdaeVar) {
        this.a = file;
        this.f = lmjVar;
        this.b = lmgVar;
        this.c = fdaeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void e() {
        if (this.d.get()) {
            throw new IllegalStateException("StorageConnection has already been disposed.");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ljq
    public final void a() {
        this.d.set(true);
        this.c.invoke();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lmx
    public final lmg b() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:14:0x002b */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:56:0x001f */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006e A[Catch: all -> 0x006f, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x006f, blocks: (B:30:0x006e, B:40:0x007f, B:39:0x007c, B:36:0x0077), top: B:56:0x001f, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v7, types: [ljq] */
    /* JADX WARN: Type inference failed for: r8v0, types: [fdau] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v13, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v9 */
    @Override // defpackage.lmx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fdau fdauVar, fcxy fcxyVar) throws Throwable {
        lly llyVar;
        boolean zC;
        Throwable th;
        Throwable th2;
        ?? r0;
        boolean z;
        llu lluVar;
        if (fcxyVar instanceof lly) {
            llyVar = (lly) fcxyVar;
            int i = llyVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                llyVar.e = i - Integer.MIN_VALUE;
            } else {
                llyVar = new lly(this, fcxyVar);
            }
        }
        Object obj = llyVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = llyVar.e;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fdauVar = llyVar.a;
                r0 = llyVar.b;
                try {
                    fctl.b(obj);
                    lluVar = r0;
                    z = fdauVar;
                    try {
                        lluVar.a();
                        th = null;
                    } catch (Throwable th3) {
                        th = th3;
                    }
                    if (th == null) {
                        throw th;
                    }
                    if (z) {
                        this.e.d();
                    }
                    return obj;
                } catch (Throwable th4) {
                    th2 = th4;
                    try {
                        r0.a();
                    } catch (Throwable th5) {
                        fcsw.a(th2, th5);
                    }
                    throw th2;
                }
            }
            fctl.b(obj);
            e();
            zC = this.e.c();
            try {
                llu lluVar2 = new llu(this.a, this.f);
                try {
                    Boolean boolValueOf = Boolean.valueOf(zC);
                    llyVar.b = lluVar2;
                    llyVar.a = zC;
                    llyVar.e = 1;
                    Object objA = fdauVar.a(lluVar2, boolValueOf, llyVar);
                    if (objA == fcylVar) {
                        return fcylVar;
                    }
                    obj = objA;
                    z = zC;
                    lluVar = lluVar2;
                    lluVar.a();
                    th = null;
                    if (th == null) {
                    }
                } catch (Throwable th6) {
                    th2 = th6;
                    fdauVar = zC;
                    r0 = lluVar2;
                    r0.a();
                    throw th2;
                }
            } catch (Throwable th7) {
                th = th7;
                if (zC) {
                    this.e.d();
                }
                throw th;
            }
        } catch (Throwable th8) {
            zC = fdauVar;
            th = th8;
            if (zC) {
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:61:0x0126 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:66:0x0131 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c9 A[Catch: all -> 0x011d, IOException -> 0x011f, TRY_ENTER, TryCatch #6 {IOException -> 0x011f, blocks: (B:38:0x00c9, B:40:0x00cf, B:43:0x00e7, B:44:0x0107, B:47:0x010e, B:54:0x011c, B:53:0x0119), top: B:70:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x010e A[Catch: all -> 0x011d, IOException -> 0x011f, TRY_ENTER, TRY_LEAVE, TryCatch #6 {IOException -> 0x011f, blocks: (B:38:0x00c9, B:40:0x00cf, B:43:0x00e7, B:44:0x0107, B:47:0x010e, B:54:0x011c, B:53:0x0119), top: B:70:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v4, types: [feav] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.io.File, java.lang.Object] */
    @Override // defpackage.lmx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(fdat fdatVar, fcxy fcxyVar) throws Throwable {
        llz llzVar;
        ?? file;
        feav feavVar;
        lme lmeVar;
        Throwable th;
        lme lmeVar2;
        feav feavVar2;
        File file2;
        if (fcxyVar instanceof llz) {
            llzVar = (llz) fcxyVar;
            int i = llzVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                llzVar.e = i - Integer.MIN_VALUE;
            } else {
                llzVar = new llz(this, fcxyVar);
            }
        }
        ?? r10 = llzVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = llzVar.e;
        try {
            try {
                try {
                    try {
                        try {
                            if (i2 == 0) {
                                fctl.b(r10);
                                e();
                                File file3 = this.a;
                                File parentFile = file3.getCanonicalFile().getParentFile();
                                if (parentFile != null) {
                                    parentFile.mkdirs();
                                    if (!parentFile.isDirectory()) {
                                        Objects.toString(file3);
                                        throw new IOException("Unable to create parent directories of ".concat(file3.toString()));
                                    }
                                }
                                feavVar = this.e;
                                llzVar.a = fdatVar;
                                llzVar.b = feavVar;
                                llzVar.e = 1;
                                if (feavVar.b(llzVar) != fcylVar) {
                                }
                                return fcylVar;
                            }
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                lmeVar2 = llzVar.f;
                                file2 = (File) llzVar.b;
                                feavVar2 = (feav) llzVar.a;
                                try {
                                    fctl.b(r10);
                                    try {
                                        lmeVar2.a();
                                        th = null;
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                    if (th == null) {
                                        throw th;
                                    }
                                    if (file2.exists()) {
                                        File file4 = this.a;
                                        file2.getClass();
                                        try {
                                            Files.move(FileRetargetClass.toPath(file2), FileRetargetClass.toPath(file4), StandardCopyOption.REPLACE_EXISTING);
                                        } catch (IOException unused) {
                                            throw new IOException("Unable to rename " + file2 + " to " + this.a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                        }
                                    }
                                    feavVar2.d();
                                    return fctx.a;
                                } catch (Throwable th3) {
                                    th = th3;
                                    try {
                                        lmeVar2.a();
                                    } catch (Throwable th4) {
                                        fcsw.a(th, th4);
                                    }
                                    throw th;
                                }
                            }
                            feav feavVar3 = (feav) llzVar.b;
                            fdat fdatVar2 = (fdat) llzVar.a;
                            fctl.b(r10);
                            feavVar = feavVar3;
                            fdatVar = fdatVar2;
                            llzVar.a = feavVar;
                            llzVar.b = file;
                            llzVar.f = lmeVar;
                            llzVar.e = 2;
                            if (fdatVar.a(lmeVar, llzVar) != fcylVar) {
                                feavVar2 = feavVar;
                                file2 = file;
                                lmeVar2 = lmeVar;
                                lmeVar2.a();
                                th = null;
                                if (th == null) {
                                }
                            }
                            return fcylVar;
                        } catch (Throwable th5) {
                            th = th5;
                            lmeVar2 = lmeVar;
                            lmeVar2.a();
                            throw th;
                        }
                        lmeVar = new lme(file, this.f);
                    } catch (IOException e) {
                        e = e;
                        if (file.exists()) {
                            file.delete();
                        }
                        throw e;
                    }
                    file = new File(this.a.getAbsolutePath() + ".tmp");
                } catch (Throwable th6) {
                    th = th6;
                    r10.d();
                    throw th;
                }
            } catch (IOException e2) {
                e = e2;
                file = fcylVar;
            }
        } catch (Throwable th7) {
            th = th7;
            r10 = llzVar;
            r10.d();
            throw th;
        }
    }
}
