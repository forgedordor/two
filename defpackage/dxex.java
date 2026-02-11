package defpackage;

import android.os.Build;
import android.util.Log;
import j$.net.URLDecoder;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dxex extends dxez {
    final /* synthetic */ dxes a;
    final /* synthetic */ dxfd b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dxex(dxfd dxfdVar, dxes dxesVar) {
        this.a = dxesVar;
        this.b = dxfdVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0485 A[Catch: all -> 0x0509, TryCatch #41 {all -> 0x0509, blocks: (B:282:0x047f, B:284:0x0485, B:285:0x04a2, B:287:0x04a8, B:288:0x04b6, B:290:0x04c1, B:291:0x04ca, B:293:0x04ce, B:295:0x04d3, B:294:0x04d1), top: B:371:0x047f }] */
    /* JADX WARN: Removed duplicated region for block: B:285:0x04a2 A[Catch: all -> 0x0509, TryCatch #41 {all -> 0x0509, blocks: (B:282:0x047f, B:284:0x0485, B:285:0x04a2, B:287:0x04a8, B:288:0x04b6, B:290:0x04c1, B:291:0x04ca, B:293:0x04ce, B:295:0x04d3, B:294:0x04d1), top: B:371:0x047f }] */
    /* JADX WARN: Removed duplicated region for block: B:298:0x04df  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x04ea A[Catch: IOException -> 0x04ee, TRY_LEAVE, TryCatch #9 {IOException -> 0x04ee, blocks: (B:299:0x04e2, B:301:0x04ea), top: B:337:0x04e2 }] */
    /* JADX WARN: Removed duplicated region for block: B:306:0x04f8  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x04fc  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x051a  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0525 A[Catch: IOException -> 0x0529, TRY_LEAVE, TryCatch #24 {IOException -> 0x0529, blocks: (B:317:0x051d, B:319:0x0525), top: B:355:0x051d }] */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0533  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0537  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0125  */
    /* JADX WARN: Type inference failed for: r14v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r19v11, types: [dxep] */
    /* JADX WARN: Type inference failed for: r19v13, types: [dxep] */
    /* JADX WARN: Type inference failed for: r21v4, types: [dxep] */
    /* JADX WARN: Type inference failed for: r9v49, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r9v51 */
    /* JADX WARN: Type inference failed for: r9v55 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() throws Throwable {
        dtzq dtzqVar;
        boolean zE;
        String str;
        File file;
        String str2;
        boolean zB;
        boolean zF;
        ecgr ecgrVar;
        dxer dxerVarA;
        ekjo ekjoVar;
        int i;
        long j;
        long j2;
        Throwable th;
        File file2;
        String str3;
        File file3;
        dxep dxepVar;
        boolean z;
        dxep dxepVarA;
        long jA;
        File file4;
        dxep dxepVar2;
        String str4;
        File file5;
        File file6;
        dxep dxepVarM;
        String headerField;
        HttpURLConnection dxepVar3;
        Throwable th2;
        ?? r9;
        dxfd dxfdVar = this.b;
        dxes dxesVar = this.a;
        synchronized (dxfdVar) {
            dtzqVar = dxesVar.k;
            zE = dxesVar.e();
            str = dxesVar.a;
            file = dxesVar.b;
            str2 = dxesVar.c;
            zB = dxen.b(str);
            zF = dxes.f(str);
            ecgrVar = dxesVar.l;
            dxerVarA = dxesVar.a();
            dxeq dxeqVar = dxesVar.i;
            ekjoVar = dxesVar.e;
            i = dxesVar.h + 1;
            dxesVar.h = i;
        }
        File file7 = new File(file, str2);
        boolean z2 = false;
        HttpURLConnection dxepVar4 = null;
        try {
        } catch (IOException e) {
            e = e;
            j2 = 0;
            z = false;
            dxepVarA = null;
            jA = j2;
            try {
                if (!dxesVar.e()) {
                }
                dxfd.j(dxepVar4);
                if (dxesVar.j != -1) {
                }
                try {
                    if (ecgrVar.a() > jA) {
                    }
                } catch (IOException e2) {
                    Log.w(dxfd.a, "Maybe reset connectionAttempts failed, see exception: ", e2);
                }
                if (!z) {
                }
            } catch (Throwable th3) {
                str3 = str2;
                file3 = file7;
                file2 = file;
                z2 = z;
                dxepVar = dxepVarA;
                th = th3;
                dxfd.j(dxepVar4);
                if (dxesVar.j != -1) {
                    dxfdVar.e();
                }
                try {
                    if (ecgrVar.a() > jA) {
                        dxesVar.h = 1;
                    }
                } catch (IOException e3) {
                    Log.w(dxfd.a, "Maybe reset connectionAttempts failed, see exception: ", e3);
                }
                if (z2) {
                    dxfdVar.i(dxesVar);
                    throw th;
                }
                dxfdVar.n(file2, str3, dtzqVar, dxepVar, file3);
                throw th;
            }
        } catch (RuntimeException e4) {
            e = e4;
            j2 = 0;
            z = false;
            dxepVarA = null;
            jA = j2;
            if (!dxesVar.e()) {
            }
            dxfd.j(dxepVar4);
            if (dxesVar.j != -1) {
            }
            if (ecgrVar.a() > jA) {
            }
            if (!z) {
            }
        } catch (Throwable th4) {
            th = th4;
            j = 0;
        }
        if (!zE) {
            if (!dxfdVar.k(dxerVarA)) {
                Log.d(dxfd.a, a.v(str, "Request didn't meet connectivity requirement before download, queueing. URL: "));
                if (dxesVar.j != -1) {
                    dxfdVar.e();
                }
                try {
                    if (ecgrVar.a() > 0) {
                        dxesVar.h = 1;
                    }
                } catch (IOException e5) {
                    Log.w(dxfd.a, "Maybe reset connectionAttempts failed, see exception: ", e5);
                }
                dxfdVar.f(dxesVar);
                return;
            }
            String str5 = dxfd.a;
            try {
                ?? V = a.v(str, "Starting download: ");
                Log.d(str5, V);
                try {
                    try {
                    } catch (IOException e6) {
                        e = e6;
                        file7 = V;
                        j2 = 0;
                        z = false;
                        dxepVarA = null;
                        jA = j2;
                        if (!dxesVar.e()) {
                        }
                        dxfd.j(dxepVar4);
                        if (dxesVar.j != -1) {
                        }
                        if (ecgrVar.a() > jA) {
                        }
                        if (!z) {
                        }
                    }
                } catch (RuntimeException e7) {
                    e = e7;
                    file7 = V;
                    j2 = 0;
                    z = false;
                    dxepVarA = null;
                    jA = j2;
                    if (!dxesVar.e()) {
                    }
                    dxfd.j(dxepVar4);
                    if (dxesVar.j != -1) {
                    }
                    if (ecgrVar.a() > jA) {
                    }
                    if (!z) {
                    }
                } catch (Throwable th5) {
                    th = th5;
                    file7 = V;
                }
            } catch (IOException e8) {
                e = e8;
            } catch (RuntimeException e9) {
                e = e9;
            } catch (Throwable th6) {
                th = th6;
            }
            if (zB) {
                try {
                    Log.v(str5, "Is data uri");
                    try {
                        InputStream inputStreamA = dxen.a(str);
                        ecgrVar.b(inputStreamA, 0L);
                        inputStreamA.close();
                        file6 = file7;
                        Log.d(dxfd.a, a.J(file6, "Data URI download complete, have file: "));
                        if (dxesVar.j != -1) {
                            dxfdVar.e();
                        }
                        file7 = file6;
                        jA = 0;
                    } catch (dxel e10) {
                        file6 = file7;
                        int i2 = e10.a;
                        String str6 = dxfd.a;
                        String strA = dxem.a(i2);
                        if (i2 == 0) {
                            throw null;
                        }
                        Log.d(str6, a.v(strA, "Data URI failed, error: "));
                        dxepVarM = dxfd.m(i2);
                    }
                } catch (IOException e11) {
                    e = e11;
                    j2 = 0;
                    z = false;
                    dxepVarA = null;
                    jA = j2;
                    if (!dxesVar.e()) {
                    }
                    dxfd.j(dxepVar4);
                    if (dxesVar.j != -1) {
                    }
                    if (ecgrVar.a() > jA) {
                    }
                    if (!z) {
                    }
                } catch (RuntimeException e12) {
                    e = e12;
                    j2 = 0;
                    z = false;
                    dxepVarA = null;
                    jA = j2;
                    if (!dxesVar.e()) {
                    }
                    dxfd.j(dxepVar4);
                    if (dxesVar.j != -1) {
                    }
                    if (ecgrVar.a() > jA) {
                    }
                    if (!z) {
                    }
                } catch (Throwable th7) {
                    th = th7;
                    j = 0;
                    th = th;
                    file2 = file;
                    str3 = str2;
                    file3 = file7;
                    dxepVar = null;
                    jA = j;
                    dxfd.j(dxepVar4);
                    if (dxesVar.j != -1) {
                    }
                    if (ecgrVar.a() > jA) {
                    }
                    if (z2) {
                    }
                }
            } else {
                file6 = file7;
                if (zF) {
                    Log.v(dxfd.a, a.v(str, "Is file uri. Saving from local file: "));
                    try {
                        try {
                        } catch (UnsupportedEncodingException | IllegalArgumentException unused) {
                            dxepVarM = new dxep(dxeo.INVALID_REQUEST, -1, a.v(str, "Badly encoded file url: "), null, null);
                        }
                    } catch (Throwable th8) {
                        th2 = th8;
                        r9 = zF;
                    }
                    try {
                        File file8 = new File(URLDecoder.decode(str, "UTF-8").replace("file:/", ""));
                        FileInputStream fileInputStream = new FileInputStream(file8);
                        try {
                            file8.length();
                            ecgrVar.b(fileInputStream, 0L);
                            Log.d(dxfd.a, a.J(file6, "File URI download complete, have file: "));
                            try {
                                fileInputStream.close();
                            } catch (IOException e13) {
                                Log.d(dxfd.a, "Error closing download file", e13);
                            }
                            if (dxesVar.j != -1) {
                            }
                            file7 = file6;
                            jA = 0;
                        } catch (FileNotFoundException e14) {
                            e = e14;
                            throw new dxfc(e, dxeo.DISK_IO_ERROR);
                        }
                    } catch (FileNotFoundException e15) {
                        e = e15;
                    } catch (Throwable th9) {
                        th2 = th9;
                        r9 = 0;
                        if (r9 == 0) {
                            throw th2;
                        }
                        try {
                            r9.close();
                            throw th2;
                        } catch (IOException e16) {
                            Log.d(dxfd.a, "Error closing download file", e16);
                            throw th2;
                        }
                    }
                } else {
                    file7 = file6;
                    String str7 = dxfd.a;
                    Log.v(str7, a.a(str, "Is http uri, downloading (uri: ", ")"));
                    HttpURLConnection httpURLConnectionB = dxfdVar.b(dxfd.a(file, str2), str);
                    try {
                        httpURLConnectionB.getClass();
                        for (String str8 : ekjoVar.x()) {
                            Iterator it = ((ekap) ekjoVar).c(str8).iterator();
                            while (it.hasNext()) {
                                httpURLConnectionB.setRequestProperty(str8, (String) it.next());
                            }
                        }
                        jA = ecgrVar.a();
                        if (jA > 0) {
                            try {
                                try {
                                    Log.v(str7, a.u(jA, "existing bytes found! "));
                                    httpURLConnectionB.setRequestProperty("Range", a.A(jA, "bytes=", "-"));
                                } catch (IOException e17) {
                                    e = e17;
                                    z = false;
                                    dxepVarA = null;
                                    dxepVar4 = httpURLConnectionB;
                                    if (!dxesVar.e()) {
                                        Log.d(dxfd.a, a.v(str, "Request failed because it was canceled: "));
                                        dxepVarA = new dxep(dxeo.CANCELED, -1, null, null, null);
                                    } else if (dxfdVar.k(dxerVarA)) {
                                        Log.w(dxfd.a, "Request failed for unknown reason, see exception: ", e);
                                        if (e instanceof dxfc) {
                                            dxfc dxfcVar = (dxfc) e;
                                            dxepVarA = dxep.a(dxfcVar.a, dxfcVar);
                                        } else {
                                            dxepVarA = dxep.a(e instanceof IOException ? dxeo.UNKNOWN_IO_ERROR : dxeo.UNKNOWN, e);
                                        }
                                    } else {
                                        Log.d(dxfd.a, a.v(str, "Request didn't meet connectivity requirement during download, queueing: "));
                                        z2 = true;
                                    }
                                    dxfd.j(dxepVar4);
                                    if (dxesVar.j != -1) {
                                        dxfdVar.e();
                                    }
                                    if (ecgrVar.a() > jA) {
                                        dxesVar.h = 1;
                                    }
                                    if (!z) {
                                        dxfdVar.i(dxesVar);
                                        return;
                                    }
                                    if (z2) {
                                        dxfdVar.f(dxesVar);
                                        return;
                                    }
                                    file5 = file;
                                    str4 = str2;
                                    file4 = file7;
                                    dxepVar2 = dxepVarA;
                                    dxfdVar.n(file5, str4, dtzqVar, dxepVar2, file4);
                                    return;
                                }
                            } catch (RuntimeException e18) {
                                e = e18;
                                z = false;
                                dxepVarA = null;
                                dxepVar4 = httpURLConnectionB;
                                if (!dxesVar.e()) {
                                }
                                dxfd.j(dxepVar4);
                                if (dxesVar.j != -1) {
                                }
                                if (ecgrVar.a() > jA) {
                                }
                                if (!z) {
                                }
                            } catch (Throwable th10) {
                                file2 = file;
                                dxepVar = null;
                                dxepVar4 = httpURLConnectionB;
                                th = th10;
                                str3 = str2;
                                file3 = file7;
                                dxfd.j(dxepVar4);
                                if (dxesVar.j != -1) {
                                }
                                if (ecgrVar.a() > jA) {
                                }
                                if (z2) {
                                }
                            }
                        }
                        try {
                            dxfdVar.o(httpURLConnectionB, dxesVar.j);
                            httpURLConnectionB.connect();
                            e = null;
                        } catch (IOException e19) {
                            e = e19;
                        }
                    } catch (IOException e20) {
                        e = e20;
                        z = false;
                        dxepVarA = null;
                        jA = 0;
                        dxepVar4 = httpURLConnectionB;
                        if (!dxesVar.e()) {
                        }
                        dxfd.j(dxepVar4);
                        if (dxesVar.j != -1) {
                        }
                        if (ecgrVar.a() > jA) {
                        }
                        if (!z) {
                        }
                    } catch (RuntimeException e21) {
                        e = e21;
                        z = false;
                        dxepVarA = null;
                        jA = 0;
                        dxepVar4 = httpURLConnectionB;
                        if (!dxesVar.e()) {
                        }
                        dxfd.j(dxepVar4);
                        if (dxesVar.j != -1) {
                        }
                        if (ecgrVar.a() > jA) {
                        }
                        if (!z) {
                        }
                    } catch (Throwable th11) {
                        j = 0;
                        file2 = file;
                        dxepVar = null;
                        dxepVar4 = httpURLConnectionB;
                        th = th11;
                        str3 = str2;
                        file3 = file7;
                        jA = j;
                        dxfd.j(dxepVar4);
                        if (dxesVar.j != -1) {
                        }
                        if (ecgrVar.a() > jA) {
                        }
                        if (z2) {
                        }
                    }
                    synchronized (dxfdVar) {
                        try {
                            if (dxesVar.e()) {
                                dxfd.j(httpURLConnectionB);
                                try {
                                    dxepVar4 = new dxep(dxeo.CANCELED, -1, null, null, null);
                                } catch (Throwable th12) {
                                    th = th12;
                                    throw th;
                                }
                            } else {
                                if (e == null) {
                                    int responseCode = httpURLConnectionB.getResponseCode();
                                    if (responseCode < 200 || responseCode >= 300) {
                                        Log.e(dxfd.a, "Non-success http response code " + responseCode + " for: " + str);
                                        if (responseCode != 416) {
                                            dxepVar3 = new dxep(dxeo.HTTP_ERROR, responseCode, null, null, null);
                                        }
                                    } else {
                                        boolean z3 = httpURLConnectionB.getResponseCode() == 206;
                                        if (z3 && jA == 0) {
                                            Log.e(dxfd.a, "Got partial HTTP response, but no existing bytes");
                                        }
                                        if (jA > 0) {
                                            if (z3) {
                                                Log.d(dxfd.a, "File " + file7.getName() + " existed (" + jA + " bytes), attempted and succeeded with range download");
                                            } else {
                                                Log.d(dxfd.a, "File " + file7.getName() + " existed, attempted range download, but server didn't response with partial content, so re-downloading whole file.");
                                            }
                                        }
                                        String headerField2 = httpURLConnectionB.getHeaderField("Transfer-Encoding");
                                        if ((headerField2 == null || headerField2.equals("identity")) && (headerField = httpURLConnectionB.getHeaderField("Content-Length")) != null) {
                                            try {
                                                Long.parseLong(headerField);
                                            } catch (NumberFormatException unused2) {
                                                Log.e(dxfd.a, a.v(headerField, "Unparseable Content-Length: "));
                                            }
                                        }
                                        try {
                                            try {
                                                InputStream inputStream = httpURLConnectionB.getInputStream();
                                                try {
                                                    try {
                                                        ecgrVar.b(inputStream, true != z3 ? 0L : jA);
                                                        try {
                                                            inputStream.close();
                                                            dxfd.j(httpURLConnectionB);
                                                            if (dxesVar.j != -1) {
                                                                dxfdVar.e();
                                                            }
                                                            try {
                                                                if (ecgrVar.a() > jA) {
                                                                    dxesVar.h = 1;
                                                                }
                                                            } catch (IOException e22) {
                                                                Log.w(dxfd.a, "Maybe reset connectionAttempts failed, see exception: ", e22);
                                                            }
                                                            file5 = file;
                                                            dxepVar2 = null;
                                                            str4 = str2;
                                                            file4 = file7;
                                                            dxfdVar.n(file5, str4, dtzqVar, dxepVar2, file4);
                                                            return;
                                                        } catch (IOException e23) {
                                                            if (!(e23 instanceof dxfc)) {
                                                                throw new dxfc(e23, dxeo.UNKNOWN_IO_ERROR);
                                                            }
                                                            throw e23;
                                                        }
                                                    } catch (IOException e24) {
                                                        if (e24 instanceof dxfc) {
                                                            throw e24;
                                                        }
                                                        if (!(e24 instanceof SocketTimeoutException)) {
                                                            throw new dxfc(e24, dxeo.UNKNOWN_IO_ERROR);
                                                        }
                                                        try {
                                                            throw new dxfc(e24, dxeo.NETWORK_IO_ERROR);
                                                        } catch (Throwable th13) {
                                                            th = th13;
                                                            z = true;
                                                            try {
                                                                try {
                                                                    try {
                                                                        inputStream.close();
                                                                        throw th;
                                                                    } catch (IOException e25) {
                                                                        if (!(e25 instanceof dxfc)) {
                                                                            throw new dxfc(e25, dxeo.UNKNOWN_IO_ERROR);
                                                                        }
                                                                        throw e25;
                                                                    }
                                                                } catch (IOException e26) {
                                                                    e = e26;
                                                                    dxepVarA = null;
                                                                    dxepVar4 = httpURLConnectionB;
                                                                    if (!dxesVar.e()) {
                                                                    }
                                                                    dxfd.j(dxepVar4);
                                                                    if (dxesVar.j != -1) {
                                                                    }
                                                                    if (ecgrVar.a() > jA) {
                                                                    }
                                                                    if (!z) {
                                                                    }
                                                                }
                                                            } catch (RuntimeException e27) {
                                                                e = e27;
                                                                dxepVarA = null;
                                                                dxepVar4 = httpURLConnectionB;
                                                                if (!dxesVar.e()) {
                                                                }
                                                                dxfd.j(dxepVar4);
                                                                if (dxesVar.j != -1) {
                                                                }
                                                                if (ecgrVar.a() > jA) {
                                                                }
                                                                if (!z) {
                                                                }
                                                            } catch (Throwable th14) {
                                                                file2 = file;
                                                                dxepVar = null;
                                                                dxepVar4 = httpURLConnectionB;
                                                                th = th14;
                                                                str3 = str2;
                                                                z2 = z;
                                                                file3 = file7;
                                                                dxfd.j(dxepVar4);
                                                                if (dxesVar.j != -1) {
                                                                }
                                                                if (ecgrVar.a() > jA) {
                                                                }
                                                                if (z2) {
                                                                }
                                                            }
                                                        }
                                                    }
                                                } catch (Throwable th15) {
                                                    th = th15;
                                                    z = false;
                                                    inputStream.close();
                                                    throw th;
                                                }
                                            } catch (ClassCastException e28) {
                                                if (Build.VERSION.SDK_INT != 26) {
                                                    throw e28;
                                                }
                                                throw new IOException("Exception in connect.", e28);
                                            }
                                        } catch (IOException e29) {
                                            throw new dxfc(e29, dxeo.RESPONSE_OPEN_ERROR);
                                        }
                                    }
                                } else {
                                    if (!(e instanceof dxfb)) {
                                        int i3 = dxfdVar.b.a;
                                        if (i >= 3) {
                                            throw new dxfc(e, dxeo.REQUEST_ERROR);
                                        }
                                        dxfd.j(httpURLConnectionB);
                                        if (dxesVar.j != -1) {
                                            dxfdVar.e();
                                        }
                                        try {
                                            if (ecgrVar.a() > jA) {
                                                dxesVar.h = 1;
                                            }
                                        } catch (IOException e30) {
                                            Log.w(dxfd.a, "Maybe reset connectionAttempts failed, see exception: ", e30);
                                        }
                                        dxfdVar.i(dxesVar);
                                        return;
                                    }
                                    dxepVar3 = new dxep(dxeo.INVALID_REQUEST, -1, e.getMessage(), null, null);
                                }
                                dxepVar4 = dxepVar3;
                            }
                            dxfd.j(httpURLConnectionB);
                            if (dxesVar.j != -1) {
                                dxfdVar.e();
                            }
                        } catch (Throwable th16) {
                            th = th16;
                        }
                    }
                }
            }
            try {
                if (ecgrVar.a() > jA) {
                    dxesVar.h = 1;
                }
            } catch (IOException e31) {
                Log.w(dxfd.a, "Maybe reset connectionAttempts failed, see exception: ", e31);
            }
            dxfdVar.n(file, str2, dtzqVar, dxepVar4, file7);
            return;
        }
        file6 = file7;
        dxepVarM = new dxep(dxeo.CANCELED, -1, null, null, null);
        if (dxesVar.j != -1) {
            dxfdVar.e();
        }
        try {
            if (ecgrVar.a() > 0) {
                dxesVar.h = 1;
            }
        } catch (IOException e32) {
            Log.w(dxfd.a, "Maybe reset connectionAttempts failed, see exception: ", e32);
        }
        dxfdVar.n(file, str2, dtzqVar, dxepVarM, file6);
    }
}
