package com.android.vcard;

import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import defpackage.a;
import defpackage.ejuf;
import defpackage.ejxk;
import defpackage.qyp;
import defpackage.qyq;
import defpackage.qyr;
import defpackage.qys;
import defpackage.qyw;
import j$.io.BufferedReaderRetargetInterface;
import j$.io.DesugarBufferedReader;
import j$.util.stream.Stream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes.dex */
public class VCardParserImpl_V21 {
    protected final String a;
    protected String b;
    public CustomBufferedReader c;
    protected final Set d;
    protected final Set e;
    private final List f;
    private boolean g;

    /* compiled from: PG */
    protected static final class CustomBufferedReader extends BufferedReader implements BufferedReaderRetargetInterface {
        private String mNextLine;
        private boolean mNextLineIsValid;
        private long mTime;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public CustomBufferedReader(Reader reader) {
            super(reader);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public long getTotalmillisecond() {
            return this.mTime;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // java.io.BufferedReader, j$.io.BufferedReaderRetargetInterface
        public /* synthetic */ Stream lines() {
            return DesugarBufferedReader.lines(this);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public String peekLine() throws IOException {
            if (!this.mNextLineIsValid) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                String line = super.readLine();
                this.mTime += System.currentTimeMillis() - jCurrentTimeMillis;
                this.mNextLine = line;
                this.mNextLineIsValid = true;
            }
            return this.mNextLine;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // java.io.BufferedReader
        public String readLine() throws IOException {
            if (this.mNextLineIsValid) {
                String str = this.mNextLine;
                this.mNextLine = null;
                this.mNextLineIsValid = false;
                return str;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            String line = super.readLine();
            this.mTime += System.currentTimeMillis() - jCurrentTimeMillis;
            return line;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public VCardParserImpl_V21() {
        this(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final String v(String str) throws qyq {
        if (!str.trim().endsWith("=")) {
            return str;
        }
        int length = str.length();
        while (str.charAt(length - 1) != '=') {
        }
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) str, 0, length);
        sb.append(VCardBuilder.VCARD_END_OF_LINE);
        while (true) {
            String strC = c();
            if (strC == null) {
                throw new qyq("File ended during parsing a Quoted-Printable String");
            }
            if (!strC.trim().endsWith("=")) {
                sb.append(strC);
                return sb.toString();
            }
            int length2 = strC.length();
            while (strC.charAt(length2 - 1) != '=') {
            }
            sb.append((CharSequence) strC, 0, length2);
            sb.append(VCardBuilder.VCARD_END_OF_LINE);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean w() throws qyq, UnsupportedEncodingException {
        String strC;
        this.b = VCardConstants.PARAM_ENCODING_8BIT;
        do {
            strC = c();
            if (strC == null) {
                return false;
            }
        } while (strC.trim().length() <= 0);
        String[] strArrSplit = strC.split(":", 2);
        if (strArrSplit.length != 2 || !ejuf.e(strArrSplit[0].trim(), VCardConstants.PROPERTY_BEGIN) || !ejuf.e(strArrSplit[1].trim(), "VCARD")) {
            throw new qyq(a.a(strC, "Expected String \"BEGIN:VCARD\" did not come (Instead, \"", "\" came)"));
        }
        List list = this.f;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((VCardInterpreter) it.next()).onEntryStarted();
        }
        s();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ((VCardInterpreter) it2.next()).onEntryEnded();
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final String x(String str) {
        int iIndexOf = str.indexOf(":");
        if (iIndexOf < 0) {
            return null;
        }
        int iIndexOf2 = str.indexOf(";");
        if (iIndexOf2 != -1) {
            iIndexOf = Math.min(iIndexOf, iIndexOf2);
        }
        return ejuf.d(str.substring(0, iIndexOf));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final boolean y(char c) {
        if (c < 'a' || c > 'z') {
            return c >= 'A' && c <= 'Z';
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected int a() {
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0036, code lost:
    
        android.util.Log.w(com.android.vcard.VCardEntryCommitter.LOG_TAG, "Found a next property during parsing a BASE64 string, which must not contain semi-colon or colon. Treat the line as next property.");
        android.util.Log.w(com.android.vcard.VCardEntryCommitter.LOG_TAG, "Problematic line: ".concat(java.lang.String.valueOf(r4.trim())));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected String b(String str) throws qyq {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        while (true) {
            String strG = g();
            if (strG == null) {
                throw new qyq("File ended during parsing BASE64 binary");
            }
            String strX = x(strG);
            if (!h().contains(strX) && !VCardConstants.PROPERTY_X_ANDROID_CUSTOM.equals(strX)) {
                c();
                if (strG.length() == 0) {
                    break;
                }
                sb.append(strG.trim());
            } else {
                break;
            }
        }
        return sb.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected String c() {
        return this.c.readLine();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected String d() throws qyq {
        String strC;
        do {
            strC = c();
            if (strC == null) {
                throw new qyq("Reached end of buffer.");
            }
        } while (strC.trim().length() <= 0);
        return strC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected String e() {
        return VCardConstants.VERSION_V21;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final String g() {
        return this.c.peekLine();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected Set h() {
        return VCardParser_V21.sKnownPropertyNameSet;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i(VCardInterpreter vCardInterpreter) {
        this.f.add(vCardInterpreter);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized void j() {
        Log.i(VCardEntryCommitter.LOG_TAG, "ParserImpl received cancel operation.");
        this.g = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void k(VCardProperty vCardProperty) {
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((VCardInterpreter) it.next()).onPropertyCreated(vCardProperty);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected void l(VCardProperty vCardProperty) throws qyp {
        if (ejuf.d(vCardProperty.getRawValue()).contains("BEGIN:VCARD")) {
            throw new qyp(null);
        }
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((VCardInterpreter) it.next()).onPropertyCreated(vCardProperty);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected void m(VCardProperty vCardProperty, String str, String str2) {
        vCardProperty.addParameter(str, str2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected void n(VCardProperty vCardProperty, String str) {
        q(vCardProperty, str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void o(VCardProperty vCardProperty, String str) throws qyq {
        String[] strArrSplit = str.split("=", 2);
        if (strArrSplit.length != 2) {
            n(vCardProperty, strArrSplit[0]);
            return;
        }
        String strD = ejuf.d(strArrSplit[0].trim());
        String strTrim = strArrSplit[1].trim();
        if (strD.equals(VCardConstants.PARAM_TYPE)) {
            q(vCardProperty, strTrim);
            return;
        }
        if (strD.equals(VCardConstants.PARAM_VALUE)) {
            if (!VCardParser_V21.sKnownValueSet.contains(ejuf.d(strTrim)) && !strTrim.startsWith("X-")) {
                Set set = this.e;
                if (!set.contains(strTrim)) {
                    set.add(strTrim);
                    Log.w(VCardEntryCommitter.LOG_TAG, String.format("The value unsupported by TYPE of %s: %s", Integer.valueOf(a()), strTrim));
                }
            }
            vCardProperty.addParameter(VCardConstants.PARAM_VALUE, strTrim);
            return;
        }
        if (strD.equals(VCardConstants.PARAM_ENCODING)) {
            String strD2 = ejuf.d(strTrim);
            if (!VCardParser_V21.sAvailableEncoding.contains(strD2) && !strD2.startsWith("X-")) {
                throw new qyq(a.a(strD2, "Unknown encoding \"", "\""));
            }
            vCardProperty.addParameter(VCardConstants.PARAM_ENCODING, strD2);
            this.b = ejuf.d(strD2);
            return;
        }
        if (strD.equals(VCardConstants.PARAM_CHARSET)) {
            vCardProperty.addParameter(VCardConstants.PARAM_CHARSET, strTrim);
            return;
        }
        if (!strD.equals(VCardConstants.PARAM_LANGUAGE)) {
            if (!strD.startsWith("X-")) {
                throw new qyq(a.a(strD, "Unknown type \"", "\""));
            }
            m(vCardProperty, strD, strTrim);
            return;
        }
        List listI = ejxk.b('-').i(strTrim);
        if (listI.size() != 2) {
            throw new qyq(a.a(strTrim, "Invalid Language: \"", "\""));
        }
        String str2 = (String) listI.get(0);
        int length = str2.length();
        for (int i = 0; i < length; i++) {
            if (!y(str2.charAt(i))) {
                throw new qyq(a.a(strTrim, "Invalid Language: \"", "\""));
            }
        }
        String str3 = (String) listI.get(1);
        int length2 = str3.length();
        for (int i2 = 0; i2 < length2; i2++) {
            if (!y(str3.charAt(i2))) {
                throw new qyq(a.a(strTrim, "Invalid Language: \"", "\""));
            }
        }
        vCardProperty.addParameter(VCardConstants.PARAM_LANGUAGE, strTrim);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void p(VCardProperty vCardProperty, String str) throws qyq, UnsupportedEncodingException {
        String strD = ejuf.d(vCardProperty.getName());
        String rawValue = vCardProperty.getRawValue();
        Collection<String> parameters = vCardProperty.getParameters(VCardConstants.PARAM_CHARSET);
        StringBuilder sb = null;
        String next = parameters != null ? parameters.iterator().next() : null;
        if (true == TextUtils.isEmpty(next)) {
            next = "UTF-8";
        }
        if (strD.equals(VCardConstants.PROPERTY_ADR) || strD.equals(VCardConstants.PROPERTY_ORG) || strD.equals(VCardConstants.PROPERTY_N)) {
            List<String> arrayList = new ArrayList<>();
            if (this.b.equals(VCardConstants.PARAM_ENCODING_QP)) {
                String strV = v(rawValue);
                vCardProperty.setRawValue(strV);
                Iterator<String> it = VCardUtils.constructListFromValue(strV, a()).iterator();
                while (it.hasNext()) {
                    arrayList.add(VCardUtils.parseQuotedPrintable(it.next(), false, "ISO-8859-1", next));
                }
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(rawValue);
                while (true) {
                    String strG = g();
                    if (strG == null || strG.length() == 0 || x(strG) != null) {
                        break;
                    }
                    c();
                    sb2.append(" ");
                    sb2.append(strG);
                }
                arrayList.addAll(VCardUtils.constructListFromValue(VCardUtils.convertStringCharset(sb2.toString(), "ISO-8859-1", next), a()));
            }
            vCardProperty.setValues(arrayList);
            Iterator it2 = this.f.iterator();
            while (it2.hasNext()) {
                ((VCardInterpreter) it2.next()).onPropertyCreated(vCardProperty);
            }
            return;
        }
        if (this.b.equals(VCardConstants.PARAM_ENCODING_QP) || (strD.equals(VCardConstants.PROPERTY_FN) && vCardProperty.getParameters(VCardConstants.PARAM_ENCODING) == null && VCardUtils.appearsLikeAndroidVCardQuotedPrintable(rawValue))) {
            String strV2 = v(rawValue);
            String quotedPrintable = VCardUtils.parseQuotedPrintable(strV2, false, "ISO-8859-1", next);
            vCardProperty.setRawValue(strV2);
            vCardProperty.setValues(quotedPrintable);
            k(vCardProperty);
            return;
        }
        if (this.b.equals(VCardConstants.PARAM_ENCODING_BASE64) || this.b.equals(VCardConstants.PARAM_ENCODING_B)) {
            try {
                try {
                    vCardProperty.setByteValue(Base64.decode(b(rawValue), 0));
                    k(vCardProperty);
                    return;
                } catch (IllegalArgumentException e) {
                    throw new qyq(a.v(rawValue, "Decode error on base64 photo: "), e);
                }
            } catch (OutOfMemoryError unused) {
                Log.e(VCardEntryCommitter.LOG_TAG, "OutOfMemoryError happened during parsing BASE64 data!");
                k(vCardProperty);
                return;
            }
        }
        if (!this.b.equals(VCardConstants.PARAM_ENCODING_7BIT) && !this.b.equals(VCardConstants.PARAM_ENCODING_8BIT) && !this.b.startsWith("X-")) {
            Log.w(VCardEntryCommitter.LOG_TAG, String.format("The encoding \"%s\" is unsupported by vCard %s", this.b, e()));
        }
        if (a() == 0) {
            while (true) {
                String strG2 = g();
                if (TextUtils.isEmpty(strG2) || strG2.charAt(0) != ' ' || "END:VCARD".contains(ejuf.d(strG2))) {
                    break;
                }
                c();
                if (sb == null) {
                    sb = new StringBuilder();
                    sb.append(rawValue);
                }
                sb.append((CharSequence) strG2, 1, strG2.length());
            }
            if (sb != null) {
                rawValue = sb.toString();
            }
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(f(VCardUtils.convertStringCharset(rawValue, "ISO-8859-1", next)));
        vCardProperty.setValues(arrayList2);
        k(vCardProperty);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void q(VCardProperty vCardProperty, String str) {
        if (!VCardParser_V21.sKnownTypeSet.contains(ejuf.d(str)) && !str.startsWith("X-")) {
            Set set = this.d;
            if (!set.contains(str)) {
                set.add(str);
                Log.w(VCardEntryCommitter.LOG_TAG, String.format("TYPE unsupported by %s: %s", Integer.valueOf(a()), str));
            }
        }
        vCardProperty.addParameter(VCardConstants.PARAM_TYPE, str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0021, code lost:
    
        android.util.Log.i(com.android.vcard.VCardEntryCommitter.LOG_TAG, "Cancel request has come. exitting parse operation.");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(InputStream inputStream) {
        if (inputStream == null) {
            throw new NullPointerException("InputStream must not be null.");
        }
        this.c = new CustomBufferedReader(new InputStreamReader(inputStream, this.a));
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((VCardInterpreter) it.next()).onVCardStarted();
        }
        while (true) {
            synchronized (this) {
                if (this.g) {
                    break;
                } else if (!w()) {
                    break;
                }
            }
        }
        Iterator it2 = this.f.iterator();
        while (it2.hasNext()) {
            ((VCardInterpreter) it2.next()).onVCardEnded();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final void s() throws qyq, UnsupportedEncodingException {
        boolean zU;
        try {
            zU = u();
        } catch (qyr unused) {
            Log.e(VCardEntryCommitter.LOG_TAG, "Invalid line which looks like some comment was found. Ignored.");
            zU = false;
        }
        while (!zU) {
            try {
                zU = u();
            } catch (qyr unused2) {
                Log.e(VCardEntryCommitter.LOG_TAG, "Invalid line which looks like some comment was found. Ignored.");
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void t(InputStream inputStream) {
        if (inputStream == null) {
            throw new NullPointerException("InputStream must not be null.");
        }
        this.c = new CustomBufferedReader(new InputStreamReader(inputStream, this.a));
        List list = this.f;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((VCardInterpreter) it.next()).onVCardStarted();
        }
        w();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ((VCardInterpreter) it2.next()).onVCardEnded();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final boolean u() throws qyq, UnsupportedEncodingException {
        boolean z;
        int i;
        String strD;
        this.b = VCardConstants.PARAM_ENCODING_8BIT;
        String strD2 = d();
        VCardProperty vCardProperty = new VCardProperty();
        int length = strD2.length();
        boolean z2 = false;
        if (length > 0 && strD2.charAt(0) == '#') {
            throw new qyr();
        }
        int i2 = 0;
        char c = 0;
        int i3 = 0;
        while (i2 < length) {
            char cCharAt = strD2.charAt(i2);
            if (c != 0) {
                z = z2;
                if (c != 1) {
                    if (cCharAt == '\"') {
                        if (ejuf.e(VCardConstants.VERSION_V21, e())) {
                            Log.w(VCardEntryCommitter.LOG_TAG, "Double-quoted params found in vCard 2.1. Silently allow it");
                        }
                        c = 1;
                    }
                } else if (cCharAt == '\"') {
                    c = 2;
                    if (ejuf.e(VCardConstants.VERSION_V21, e())) {
                        Log.w(VCardEntryCommitter.LOG_TAG, "Double-quoted params found in vCard 2.1. Silently allow it");
                    }
                } else if (cCharAt == ';') {
                    i = i2 + 1;
                    o(vCardProperty, strD2.substring(i3, i2));
                    i3 = i;
                } else if (cCharAt == ':') {
                    int i4 = length - 1;
                    o(vCardProperty, strD2.substring(i3, i2));
                    vCardProperty.setRawValue(i2 < i4 ? strD2.substring(i2 + 1) : "");
                    strD = ejuf.d(vCardProperty.getName());
                    String rawValue = vCardProperty.getRawValue();
                    if (strD.equals(VCardConstants.PROPERTY_BEGIN)) {
                        if (strD.equals(VCardConstants.PROPERTY_END)) {
                            if (ejuf.e(rawValue, "VCARD")) {
                                return true;
                            }
                            throw new qyq("Unknown END type: ".concat(String.valueOf(rawValue)));
                        }
                        String rawValue2 = vCardProperty.getRawValue();
                        if (strD.equals(VCardConstants.PROPERTY_AGENT)) {
                            l(vCardProperty);
                        } else {
                            if (!h().contains(ejuf.d(strD)) && !strD.startsWith("X-")) {
                                Set set = this.d;
                                if (!set.contains(strD)) {
                                    set.add(strD);
                                    Log.w(VCardEntryCommitter.LOG_TAG, "Property name unsupported by vCard " + e() + ": " + strD);
                                }
                            }
                            if (strD.equals(VCardConstants.PROPERTY_VERSION) && !rawValue2.equals(e())) {
                                throw new qyw("Incompatible version: " + rawValue2 + " != " + e());
                            }
                            p(vCardProperty, strD);
                        }
                    } else {
                        if (!ejuf.e(rawValue, "VCARD")) {
                            throw new qyq("Unknown BEGIN type: ".concat(String.valueOf(rawValue)));
                        }
                        List list = this.f;
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            ((VCardInterpreter) it.next()).onEntryStarted();
                        }
                        s();
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            ((VCardInterpreter) it2.next()).onEntryEnded();
                        }
                    }
                    return z;
                }
            } else {
                z = z2;
                if (cCharAt == ':') {
                    int i5 = length - 1;
                    vCardProperty.setName(strD2.substring(i3, i2));
                    vCardProperty.setRawValue(i2 < i5 ? strD2.substring(i2 + 1) : "");
                    strD = ejuf.d(vCardProperty.getName());
                    String rawValue3 = vCardProperty.getRawValue();
                    if (strD.equals(VCardConstants.PROPERTY_BEGIN)) {
                    }
                    return z;
                }
                i = i2 + 1;
                if (cCharAt == '.') {
                    String strSubstring = strD2.substring(i3, i2);
                    if (strSubstring.length() == 0) {
                        Log.w(VCardEntryCommitter.LOG_TAG, "Empty group found. Ignoring.");
                    } else {
                        vCardProperty.addGroup(strSubstring);
                    }
                    i3 = i;
                } else if (cCharAt == ';') {
                    vCardProperty.setName(strD2.substring(i3, i2));
                    i3 = i;
                    c = 1;
                }
            }
            i2++;
            z2 = z;
        }
        throw new qys(a.a(strD2, "Invalid line: \"", "\""));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public VCardParserImpl_V21(byte[] bArr) {
        this.f = new ArrayList();
        this.d = new HashSet();
        this.e = new HashSet();
        this.a = "ISO-8859-1";
    }

    protected String f(String str) {
        return str;
    }
}
