package defpackage;

import android.content.Context;
import android.net.Uri;
import j$.util.Optional;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dnoe {
    public static final Locale a;
    public final dnnv b;
    private final fdjx c;
    private final ecev d;
    private final Optional e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        Locale locale = Locale.US;
        locale.getClass();
        a = locale;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dnoe(fdjx fdjxVar, Optional optional, ecev ecevVar, Optional optional2) {
        fdjxVar.getClass();
        ecevVar.getClass();
        this.c = fdjxVar;
        this.d = ecevVar;
        this.e = optional2;
        this.b = (dnnv) fdct.b(optional);
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public static final void c(InputStream inputStream, File file, final Locale locale) throws IOException {
        final ZipInputStream zipInputStream = new ZipInputStream(inputStream);
        try {
            fdep fdepVar = new fdep(new fdeq(fdey.d(new fdae() { // from class: dnnz
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    Locale locale2 = dnoe.a;
                    return zipInputStream.getNextEntry();
                }
            }), true, new fdap() { // from class: dnoa
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    ZipEntry zipEntry = (ZipEntry) obj;
                    Locale locale2 = dnoe.a;
                    zipEntry.getClass();
                    boolean z = false;
                    if (!zipEntry.isDirectory()) {
                        if (fdbq.f(ebta.a(zipEntry), dngl.a(locale))) {
                            z = true;
                        }
                    }
                    return Boolean.valueOf(z);
                }
            }));
            while (fdepVar.hasNext()) {
                File parentFile = file.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                file.createNewFile();
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    fczk.b(zipInputStream, fileOutputStream);
                    fczl.a(fileOutputStream, null);
                    zipInputStream.closeEntry();
                } finally {
                }
            }
            fczl.a(zipInputStream, null);
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Object d(Context context, Locale locale, fcxy fcxyVar) {
        return fdin.a(this.c.hE(), new dnoc(context, locale, this, null), fcxyVar);
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(dnnv dnnvVar, Locale locale, File file, fcxy fcxyVar) throws Throwable {
        dnob dnobVar;
        Object obj;
        if (fcxyVar instanceof dnob) {
            dnobVar = (dnob) fcxyVar;
            int i = dnobVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dnobVar.d = i - Integer.MIN_VALUE;
            } else {
                dnobVar = new dnob(this, fcxyVar);
            }
        }
        Object objA = dnobVar.b;
        Object obj2 = fcyl.a;
        int i2 = dnobVar.d;
        if (i2 == 0) {
            fctl.b(objA);
            String strA = dngl.a(locale);
            dnobVar.e = locale;
            dnobVar.a = file;
            dnobVar.d = 1;
            objA = dnnvVar.a(strA, dnobVar);
            obj = file;
            if (objA == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj3 = dnobVar.a;
            locale = dnobVar.e;
            fctl.b(objA);
            obj = obj3;
        }
        Uri uri = (Uri) objA;
        if (uri != null) {
            Closeable closeable = (Closeable) this.d.c(uri, new echh());
            try {
                InputStream inputStream = (InputStream) closeable;
                inputStream.getClass();
                c(inputStream, (File) obj, locale);
                fczl.a(closeable, null);
            } finally {
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r8v10, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r9v6, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a2, code lost:
    
        if (r10 != r1) goto L33;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x006d -> B:16:0x003f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Context context, List list, fcxy fcxyVar) throws Throwable {
        dnod dnodVar;
        ArrayList arrayList;
        Object obj;
        Iterator it;
        if (fcxyVar instanceof dnod) {
            dnodVar = (dnod) fcxyVar;
            int i = dnodVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                dnodVar.f = i - Integer.MIN_VALUE;
            } else {
                dnodVar = new dnod(this, fcxyVar);
            }
        }
        Object objD = dnodVar.d;
        Object obj2 = fcyl.a;
        int i2 = dnodVar.f;
        if (i2 == 0) {
            fctl.b(objD);
            arrayList = new ArrayList();
            Iterator it2 = list.iterator();
            obj = context;
            it = it2;
            if (it.hasNext()) {
            }
            return obj2;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objD);
            return fcva.h(objD);
        }
        Object obj3 = dnodVar.c;
        Object obj4 = dnodVar.b;
        Object obj5 = dnodVar.a;
        fctl.b(objD);
        dnod dnodVar2 = dnodVar;
        ArrayList arrayList2 = obj4;
        obj = obj5;
        Iterator it3 = obj3;
        dnod dnodVar3 = dnodVar2;
        File file = (File) objD;
        if (file != null) {
            arrayList2.add(file);
        }
        arrayList = arrayList2;
        dnodVar = dnodVar3;
        it = it3;
        if (it.hasNext()) {
            Locale locale = (Locale) it.next();
            dnodVar.a = obj;
            dnodVar.b = arrayList;
            dnodVar.c = it;
            dnodVar.f = 1;
            Object objD2 = d((Context) obj, locale, dnodVar);
            if (objD2 != obj2) {
                dnodVar2 = dnodVar;
                arrayList2 = arrayList;
                objD = objD2;
                it3 = it;
                dnod dnodVar32 = dnodVar2;
                File file2 = (File) objD;
                if (file2 != null) {
                }
                arrayList = arrayList2;
                dnodVar = dnodVar32;
                it = it3;
                if (it.hasNext()) {
                    if (!fdbq.f(fdct.b(this.e), true) || !arrayList.isEmpty()) {
                        return arrayList;
                    }
                    Locale locale2 = a;
                    dnodVar.a = null;
                    dnodVar.b = null;
                    dnodVar.c = null;
                    dnodVar.f = 2;
                    objD = d((Context) obj, locale2, dnodVar);
                }
            }
        }
        return obj2;
    }
}
