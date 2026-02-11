package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class mib extends mhf implements mhl {
    private final String a;
    private final mii b;
    private final mii c;
    private mht d;
    private HttpURLConnection e;
    private InputStream f;
    private boolean g;
    private int h;
    private long i;
    private long j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public mib(String str, mii miiVar) {
        super(true);
        this.a = str;
        this.b = miiVar;
        this.c = new mii();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void k() {
        HttpURLConnection httpURLConnection = this.e;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                mff.d("DefaultHttpDataSource", "Unexpected error while disconnecting", e);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mah
    public final int a(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        try {
            long j = this.i;
            if (j != -1) {
                long j2 = j - this.j;
                if (j2 == 0) {
                    return -1;
                }
                i2 = (int) Math.min(i2, j2);
            }
            InputStream inputStream = this.f;
            String str = mgb.a;
            int i3 = inputStream.read(bArr, i, i2);
            if (i3 == -1) {
                return -1;
            }
            this.j += i3;
            g(i3);
            return i3;
        } catch (IOException e) {
            String str2 = mgb.a;
            throw mif.a(e, 2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:102:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01bf  */
    @Override // defpackage.mhl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long b(mht mhtVar) throws IOException, NumberFormatException {
        boolean z;
        long j;
        long j2;
        long j3;
        long jMax;
        this.d = mhtVar;
        this.j = 0L;
        this.i = 0L;
        j();
        try {
            URL url = new URL(mhtVar.a.toString());
            int i = mhtVar.b;
            byte[] bArr = mhtVar.c;
            long j4 = mhtVar.e;
            long j5 = mhtVar.f;
            boolean zB = mhtVar.b(1);
            Map map = mhtVar.d;
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            httpURLConnection.setConnectTimeout(8000);
            httpURLConnection.setReadTimeout(8000);
            HashMap map2 = new HashMap();
            map2.putAll(this.b.a());
            map2.putAll(this.c.a());
            map2.putAll(map);
            for (Map.Entry entry : map2.entrySet()) {
                httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
            Pattern pattern = mij.a;
            String str = j4 == 0 ? null : "bytes=" + j4 + "-";
            if (str != null) {
                httpURLConnection.setRequestProperty("Range", str);
            }
            String str2 = this.a;
            if (str2 != null) {
                httpURLConnection.setRequestProperty("User-Agent", str2);
            }
            httpURLConnection.setRequestProperty("Accept-Encoding", true == zB ? "gzip" : "identity");
            httpURLConnection.setInstanceFollowRedirects(true);
            httpURLConnection.setDoOutput(bArr != null);
            httpURLConnection.setRequestMethod(mht.a(i));
            if (bArr != null) {
                httpURLConnection.setFixedLengthStreamingMode(bArr.length);
                httpURLConnection.connect();
                OutputStream outputStream = httpURLConnection.getOutputStream();
                outputStream.write(bArr);
                outputStream.close();
            } else {
                httpURLConnection.connect();
            }
            this.e = httpURLConnection;
            this.h = httpURLConnection.getResponseCode();
            httpURLConnection.getResponseMessage();
            int i2 = this.h;
            if (i2 < 200 || i2 > 299) {
                Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                if (this.h == 416) {
                    String headerField = httpURLConnection.getHeaderField("Content-Range");
                    if (TextUtils.isEmpty(headerField)) {
                        z = true;
                        if (mhtVar.e == j) {
                            this.g = z;
                            i(mhtVar);
                            long j6 = mhtVar.f;
                            return 0L;
                        }
                    } else {
                        Matcher matcher = mij.b.matcher(headerField);
                        if (matcher.matches()) {
                            z = true;
                            String strGroup = matcher.group(1);
                            mee.f(strGroup);
                            j = Long.parseLong(strGroup);
                        }
                        if (mhtVar.e == j) {
                        }
                    }
                }
                InputStream errorStream = httpURLConnection.getErrorStream();
                try {
                    if (errorStream != null) {
                        elec.b(errorStream);
                    } else {
                        String str3 = mgb.a;
                    }
                } catch (IOException unused) {
                    String str4 = mgb.a;
                }
                k();
                throw new mih(this.h, this.h == 416 ? new mhp(2008) : null, headerFields);
            }
            httpURLConnection.getContentType();
            if (this.h == 200) {
                j = mhtVar.e;
                if (j == 0) {
                    j = 0;
                }
            }
            boolean zEqualsIgnoreCase = "gzip".equalsIgnoreCase(httpURLConnection.getHeaderField("Content-Encoding"));
            if (zEqualsIgnoreCase) {
                j2 = 0;
                j3 = j;
                long j7 = mhtVar.f;
                this.i = -1L;
            } else {
                long j8 = mhtVar.f;
                String headerField2 = httpURLConnection.getHeaderField("Content-Length");
                String headerField3 = httpURLConnection.getHeaderField("Content-Range");
                j2 = 0;
                if (TextUtils.isEmpty(headerField2)) {
                    j3 = j;
                    jMax = -1;
                    if (!TextUtils.isEmpty(headerField3)) {
                    }
                    this.i = jMax != -1 ? jMax - j3 : -1L;
                } else {
                    try {
                        j3 = j;
                        jMax = Long.parseLong(headerField2);
                    } catch (NumberFormatException unused2) {
                        mff.c("HttpUtil", "Unexpected Content-Length [" + headerField2 + "]");
                    }
                    if (!TextUtils.isEmpty(headerField3)) {
                        Matcher matcher2 = mij.a.matcher(headerField3);
                        if (matcher2.matches()) {
                            try {
                                String strGroup2 = matcher2.group(2);
                                mee.f(strGroup2);
                                long j9 = Long.parseLong(strGroup2);
                                String strGroup3 = matcher2.group(1);
                                mee.f(strGroup3);
                                long j10 = (j9 - Long.parseLong(strGroup3)) + 1;
                                if (jMax < 0) {
                                    jMax = j10;
                                } else if (jMax != j10) {
                                    mff.f("HttpUtil", "Inconsistent headers [" + headerField2 + "] [" + headerField3 + "]");
                                    jMax = Math.max(jMax, j10);
                                }
                            } catch (NumberFormatException unused3) {
                                mff.c("HttpUtil", "Unexpected Content-Range [" + headerField3 + "]");
                            }
                        }
                    }
                    this.i = jMax != -1 ? jMax - j3 : -1L;
                }
            }
            try {
                this.f = httpURLConnection.getInputStream();
                if (zEqualsIgnoreCase) {
                    this.f = new GZIPInputStream(this.f);
                }
                this.g = true;
                i(mhtVar);
                if (j3 != j2) {
                    try {
                        byte[] bArr2 = new byte[4096];
                        long j11 = j3;
                        while (j11 > j2) {
                            int iMin = (int) Math.min(j11, 4096L);
                            InputStream inputStream = this.f;
                            String str5 = mgb.a;
                            int i3 = inputStream.read(bArr2, 0, iMin);
                            if (Thread.currentThread().isInterrupted()) {
                                throw new mif(new InterruptedIOException(), 2000, 1);
                            }
                            if (i3 == -1) {
                                throw new mif();
                            }
                            j11 -= i3;
                            g(i3);
                        }
                    } catch (IOException e) {
                        k();
                        if (e instanceof mif) {
                            throw ((mif) e);
                        }
                        throw new mif(e, 2000, 1);
                    }
                }
                return this.i;
            } catch (IOException e2) {
                k();
                throw new mif(e2, 2000, 1);
            }
        } catch (IOException e3) {
            k();
            throw mif.a(e3, 1);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mhl
    public final Uri c() {
        HttpURLConnection httpURLConnection = this.e;
        if (httpURLConnection != null) {
            return Uri.parse(httpURLConnection.getURL().toString());
        }
        mht mhtVar = this.d;
        if (mhtVar != null) {
            return mhtVar.a;
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.mhl
    public final void d() {
        try {
            InputStream inputStream = this.f;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    String str = mgb.a;
                    throw new mif(e, 2000, 3);
                }
            }
        } finally {
            this.f = null;
            k();
            if (this.g) {
                this.g = false;
                h();
            }
            this.e = null;
            this.d = null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mhf, defpackage.mhl
    public final Map e() {
        HttpURLConnection httpURLConnection = this.e;
        return httpURLConnection == null ? ekoj.a : new mia(httpURLConnection.getHeaderFields());
    }
}
