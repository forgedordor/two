package defpackage;

import android.content.Context;
import android.net.TrafficStats;
import android.net.Uri;
import android.os.Process;
import android.text.TextUtils;
import com.google.android.ims.filetransfer.http.runnable.GenericFileTransferException;
import com.google.android.ims.provisioning.config.InstantMessageConfiguration;
import com.google.android.ims.rcsservice.filetransfer.FileTransferEvent;
import j$.time.Duration;
import j$.util.Objects;
import j$.util.Optional;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dffo extends dfig {
    static final dfny a = dfod.a(177199430);
    private static final byte[] b = new byte[0];
    private final dfgs k;
    private final dgfu l;
    private final String m;
    private final Optional n;
    private final int o;
    private final String p;
    private final String q;
    private final fcsu r;
    private long s;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dffo(Context context, dfdv dfdvVar, dgfu dgfuVar, fcsu fcsuVar, dfgs dfgsVar, long j, String str, InstantMessageConfiguration instantMessageConfiguration, dfif dfifVar, String str2, Optional optional, int i, deyb deybVar, String str3) {
        super(context, j, str, instantMessageConfiguration, dfifVar, dfdvVar, deybVar, fcsuVar);
        this.l = dgfuVar;
        this.m = str2;
        this.n = optional;
        this.o = i;
        this.k = dfgsVar;
        this.p = str3;
        this.q = dfhq.e(str2);
        this.r = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r6v7, resolved type: V */
    /* JADX WARN: Multi-variable type inference failed */
    private final dfgr j(Optional optional) throws GenericFileTransferException {
        dhja.k("Using HttpDownloadStrategy to download the file.", new Object[0]);
        if (optional.isPresent()) {
            this.k.c(this.p, this.m, ((Long) optional.get()).longValue());
        } else {
            this.k.b(this.p, this.m);
        }
        try {
            return (dfgr) this.k.a().get(dfpe.a(), TimeUnit.SECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            if (e.getCause() instanceof GenericFileTransferException) {
                throw ((GenericFileTransferException) e.getCause());
            }
            throw new IllegalStateException("Download response future not present", e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void k(File file) throws IOException {
        if (file.delete()) {
            return;
        }
        this.h.a(ewkx.FILE_TRANSFER_FAILURE_REASON_FAILED_TO_DELETE_A_FILE);
        throw new IOException("Unable to delete file " + file.getName() + ". Aborting.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void l() {
        dfgs dfgsVar = this.k;
        if (Objects.isNull(dfgsVar)) {
            Objects.isNull(null);
        } else {
            dhja.k("Closing the connection in HttpDownloadStrategy", new Object[0]);
            dfgsVar.close();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void m(Exception exc) {
        int i;
        b(dfek.e);
        if (this.j) {
            dhja.o("Download canceled", new Object[0]);
            this.h.a(ewkx.FILE_TRANSFER_FAILURE_REASON_FILE_TRANSFER_CANCELLED);
            i = 5;
        } else {
            dhja.s(exc, "Unable to download file", new Object[0]);
            this.h.a(ewkx.FILE_TRANSFER_FAILURE_REASON_SESSION_ERROR);
            i = 8;
        }
        d(20013, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02e8 A[Catch: all -> 0x027e, TryCatch #8 {all -> 0x027e, blocks: (B:3:0x0012, B:52:0x01b3, B:88:0x027a, B:89:0x027d, B:95:0x0284, B:97:0x028a, B:99:0x02a2, B:109:0x02cc, B:116:0x02ed, B:110:0x02dc, B:112:0x02e2, B:113:0x02e5, B:114:0x02e8, B:115:0x02eb), top: B:126:0x0012, inners: #10, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02eb A[Catch: all -> 0x027e, TryCatch #8 {all -> 0x027e, blocks: (B:3:0x0012, B:52:0x01b3, B:88:0x027a, B:89:0x027d, B:95:0x0284, B:97:0x028a, B:99:0x02a2, B:109:0x02cc, B:116:0x02ed, B:110:0x02dc, B:112:0x02e2, B:113:0x02e5, B:114:0x02e8, B:115:0x02eb), top: B:126:0x0012, inners: #10, #9 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() throws NumberFormatException {
        dfek dfekVarA;
        int i;
        long j;
        deyb deybVar;
        String str;
        String str2;
        String str3;
        String strD;
        Optional optionalOf;
        int i2;
        String str4;
        FileTransferEvent fileTransferEvent;
        dhja.c("FileDownloadRunnable starting: %s", toString());
        try {
            try {
                try {
                    i = this.o;
                    j = i;
                    d(20001, j);
                    d(20002, j);
                    d(20010, j);
                    deybVar = this.h;
                    deybVar.c(2);
                    deybVar.c(3);
                    TrafficStats.setThreadStatsTag(Process.myPid());
                    try {
                        str = this.q;
                        deybVar.d(str, 2, ekoj.a);
                        this.s = dhkl.a().longValue();
                        str2 = this.e;
                        dgfu dgfuVar = this.l;
                        dfny dfnyVar = dfhq.a;
                        str3 = str2 + j;
                        strD = dgfuVar.d();
                    } catch (Throwable th) {
                        l();
                        throw th;
                    }
                } finally {
                    TrafficStats.clearThreadStatsTag();
                }
            } catch (dfih e) {
                dhja.k("HttpResponseException thrown %s", e);
                int i3 = e.a;
                Duration duration = e.b;
                if (i3 == 401) {
                    dfekVarA = dfek.f;
                    b(dfekVarA);
                    i(h(dfekVarA), ((dfeg) dfekVarA).b);
                } else if (i3 == 410) {
                    dfekVarA = dfek.d;
                    b(dfekVarA);
                    i(h(dfekVarA), ((dfeg) dfekVarA).b);
                } else {
                    if (i3 != 422) {
                        if (i3 == 403) {
                            dfekVarA = dfpe.o() ? dfek.f : dfek.d;
                        } else if (i3 != 404) {
                            dfej dfejVarC = dfek.c();
                            dfejVarC.c(3);
                            dfejVarC.b(duration);
                            dfekVarA = dfejVarC.a();
                        }
                    }
                    b(dfekVarA);
                    i(h(dfekVarA), ((dfeg) dfekVarA).b);
                }
            } catch (IllegalStateException e2) {
                e = e2;
                m(e);
            }
        } catch (GenericFileTransferException e3) {
            dhja.k("GenericFileTransferException thrown %s", e3);
            this.h.a(e3.a());
            m(e3);
        } catch (IOException e4) {
            e = e4;
            m(e);
        }
        if (TextUtils.isEmpty(strD)) {
            throw new IOException(String.format("Unable to obtain default target directory for: %s", strD));
        }
        if (!dfhq.h(strD)) {
            throw new IOException(String.format("Unable to create default target directory: %s", strD));
        }
        File file = new File(new File(strD), str3);
        if (file.exists()) {
            long length = file.length();
            if (length >= j) {
                dhja.q("Size of the temporary file is bigger than the expected size. Re-downloading from start to avoid corruption.", new Object[0]);
                k(file);
                optionalOf = Optional.empty();
            } else {
                optionalOf = Optional.of(Long.valueOf(length));
            }
        } else {
            optionalOf = Optional.empty();
        }
        if (Objects.isNull(this.k)) {
            if (!optionalOf.isPresent()) {
                throw null;
            }
            throw null;
        }
        dfgr dfgrVarJ = j(optionalOf);
        int iA = dfgrVarJ.a();
        String str5 = (String) dfgrVarJ.b().get("Retry-After");
        boolean zIsPresent = optionalOf.isPresent();
        deybVar.b(str, iA, dhkl.a().longValue() - this.s);
        if (iA != 200) {
            if (zIsPresent) {
                if (iA != 206) {
                }
            }
            try {
                if (!TextUtils.isEmpty(str5)) {
                    try {
                        i2 = Integer.parseInt(str5);
                    } catch (NumberFormatException unused) {
                        this.h.a(ewkx.FILE_TRANSFER_FAILURE_REASON_INVALID_RETRY_AFTER_VALUE);
                        throw new IOException("Invalid retry after value: ".concat(String.valueOf(str5)));
                    }
                } else {
                    if (iA == 503) {
                        deybVar.a(ewkx.FILE_TRANSFER_FAILURE_REASON_INVALID_RETRY_AFTER_VALUE);
                        throw new IOException("No retry after value in 503 response");
                    }
                    i2 = 0;
                }
                if (i2 > 0) {
                    try {
                        this.h.c(4);
                    } catch (IOException e5) {
                        e = e5;
                        dhja.i(e, "Exception while extracting retry-after", new Object[0]);
                        throw new dfih(iA, Duration.ofSeconds(i2));
                    }
                }
            } catch (IOException e6) {
                e = e6;
                i2 = 0;
            }
            throw new dfih(iA, Duration.ofSeconds(i2));
        }
        if (optionalOf.isPresent() && "none".equals((String) dfgrVarJ.b().get("Accept-Ranges"))) {
            dhja.q("This web server does not support resuming downloads. Re-downloading from start.", new Object[0]);
            k(file);
        }
        Optional optionalC = dfgrVarJ.c();
        if (!Objects.isNull(this.k) && optionalC.isEmpty()) {
            throw new IllegalStateException("Input stream not present in the HTTP response obtained from the HttpDownloadStrategy.");
        }
        Object obj = optionalC.get();
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file, true));
        byte[] bArr = new byte[20480];
        int length2 = (int) file.length();
        while (length2 < i) {
            try {
                e();
                int i4 = ((InputStream) obj).read(bArr);
                if (i4 < 0) {
                    deybVar.a(ewkx.FILE_TRANSFER_FAILURE_REASON_WRITING_TO_FILE_FAILED);
                    throw new IOException("Socket closed prematurely");
                }
                bufferedOutputStream.write(bArr, 0, i4);
                length2 += i4;
                long j2 = FileTransferEvent.j(length2, i);
                if (((Boolean) a.a()).booleanValue()) {
                    str4 = str2;
                    fileTransferEvent = new FileTransferEvent(20012, this.c, j2, str4);
                } else {
                    str4 = str2;
                    fileTransferEvent = new FileTransferEvent(20012, this.c, j2);
                }
                this.f.b(fileTransferEvent, dhjl.FILE_DOWNLOAD_RUNNABLE);
                str2 = str4;
            } catch (Throwable th2) {
                bufferedOutputStream.flush();
                bufferedOutputStream.close();
                ((InputStream) obj).close();
                throw th2;
            }
        }
        if (length2 > i) {
            deybVar.a(ewkx.FILE_TRANSFER_FAILURE_REASON_WRITING_TO_FILE_FAILED);
            throw new IOException("Got more bytes than expected! File is corrupt");
        }
        bufferedOutputStream.flush();
        bufferedOutputStream.close();
        ((InputStream) obj).close();
        Uri uriB = dfhq.b(this.g, (String) this.n.orElse(null), file, this.l);
        l();
        c(b, uriB);
        this.h.c(6);
        d(20011, 0L);
    }
}
