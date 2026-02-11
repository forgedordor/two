package defpackage;

import com.google.android.ims.provisioning.config.InstantMessageConfiguration;
import j$.util.Collection;
import j$.util.Map;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.function.Supplier;
import org.chromium.net.UrlResponseInfo;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class atcz implements atdd {
    private final dggz a;
    private final atdk b;
    private int c = 0;
    private Optional d = Optional.empty();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public atcz(dggz dggzVar, atdk atdkVar) {
        this.a = dggzVar;
        this.b = atdkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:129:0x019a A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0187 A[Catch: atdh -> 0x0328, TryCatch #1 {atdh -> 0x0328, blocks: (B:7:0x0021, B:8:0x0092, B:10:0x0098, B:14:0x00b4, B:40:0x0114, B:50:0x0163, B:51:0x017e, B:53:0x0187, B:55:0x0191, B:57:0x01a3, B:59:0x01ad, B:61:0x01b1, B:64:0x01b7, B:66:0x01dc, B:68:0x01e4, B:70:0x01ec, B:72:0x01f2, B:74:0x020a, B:76:0x0212, B:78:0x0218, B:79:0x0233, B:81:0x0245, B:83:0x0262, B:85:0x02a5, B:86:0x02b1, B:82:0x0256, B:87:0x02c5, B:88:0x02cc, B:89:0x02cd, B:90:0x02df, B:91:0x02e0, B:92:0x02e7, B:93:0x02e8, B:94:0x02ef, B:95:0x02f0, B:96:0x02f7, B:97:0x02f8, B:99:0x0301, B:100:0x0306, B:102:0x030a, B:103:0x030f, B:105:0x0313, B:106:0x0318, B:107:0x0327), top: B:124:0x0021 }] */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v50 */
    @Override // defpackage.atdd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final eiju a() throws atdh {
        String str;
        String str2;
        String strA;
        ekha ekhaVar;
        ?? r5;
        ekha ekhaVar2;
        atcz atczVar = this;
        if (atczVar.c >= 2) {
            throw new atdf();
        }
        ekha ekhaVar3 = new ekha();
        ekhaVar3.l("User-Agent", atczVar.b.a());
        try {
            if (atczVar.c > 0) {
                try {
                    InstantMessageConfiguration instantMessageConfigurationO = ((dgiq) atczVar.a.l().orElseThrow()).o();
                    String str3 = instantMessageConfigurationO.mFtHttpContentServerUser;
                    String str4 = instantMessageConfigurationO.mFtHttpContentServerPassword;
                    UrlResponseInfo urlResponseInfo = (UrlResponseInfo) atczVar.d.orElseThrow(new Supplier() { // from class: atcy
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Supplier
                        public final Object get() {
                            return new IllegalStateException("Required response info is missing");
                        }
                    });
                    Map<String, List<String>> allHeaders = urlResponseInfo.getAllHeaders();
                    int i = ekgb.d;
                    String str5 = (String) Collection.EL.stream((List) Map.EL.getOrDefault(allHeaders, "WWW-Authenticate", ekoe.a)).findFirst().orElseThrow(new Supplier() { // from class: atcx
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Supplier
                        public final Object get() {
                            return new atdh(String.format("No \"%s\" header found in response", "WWW-Authenticate"));
                        }
                    });
                    boolean z = false;
                    String str6 = urlResponseInfo.getUrlChain().get(0);
                    atdm atdmVar = new atdm(str5);
                    atcs atcsVar = new atcs();
                    atcsVar.c("");
                    atcsVar.b("");
                    atcsVar.a("");
                    atdmVar.d();
                    atcsVar.c(atdmVar.a());
                    atdmVar.d();
                    while (!atdmVar.e()) {
                        String strA2 = atdmVar.a();
                        atdmVar.d();
                        String str7 = atdmVar.b;
                        boolean z2 = z;
                        atdmVar.c(str7.charAt(atdmVar.c) == '=' ? true : z2);
                        atdmVar.c++;
                        atdmVar.d();
                        switch (strA2.hashCode()) {
                            case -1326197564:
                                if (!strA2.equals("domain")) {
                                    r5 = -1;
                                    break;
                                } else {
                                    r5 = 1;
                                    break;
                                }
                            case -1010695135:
                                if (strA2.equals("opaque")) {
                                    r5 = 5;
                                    break;
                                }
                                break;
                            case 112146:
                                if (strA2.equals("qop")) {
                                    r5 = 2;
                                    break;
                                }
                                break;
                            case 105002991:
                                if (strA2.equals("nonce")) {
                                    r5 = 3;
                                    break;
                                }
                                break;
                            case 108386959:
                                if (strA2.equals("realm")) {
                                    r5 = z2;
                                    break;
                                }
                                break;
                            case 109757337:
                                if (strA2.equals("stale")) {
                                    r5 = 4;
                                    break;
                                }
                                break;
                            case 225490031:
                                if (strA2.equals("algorithm")) {
                                    r5 = 6;
                                    break;
                                }
                                break;
                        }
                        switch (r5) {
                            case 0:
                                atcsVar.b(atdmVar.b());
                                ekhaVar2 = ekhaVar3;
                                atdmVar.d();
                                if (atdmVar.e() && str7.charAt(atdmVar.c) == ',') {
                                    atdmVar.c++;
                                    atdmVar.d();
                                }
                                atczVar = this;
                                z = z2;
                                ekhaVar3 = ekhaVar2;
                                break;
                            case 1:
                                atcsVar.c = Optional.of(atdmVar.b());
                                ekhaVar2 = ekhaVar3;
                                atdmVar.d();
                                if (atdmVar.e()) {
                                    break;
                                }
                                atczVar = this;
                                z = z2;
                                ekhaVar3 = ekhaVar2;
                            case 2:
                                atcsVar.d = Optional.of(atdmVar.b());
                                ekhaVar2 = ekhaVar3;
                                atdmVar.d();
                                if (atdmVar.e()) {
                                }
                                atczVar = this;
                                z = z2;
                                ekhaVar3 = ekhaVar2;
                                break;
                            case 3:
                                atcsVar.a(atdmVar.b());
                                ekhaVar2 = ekhaVar3;
                                atdmVar.d();
                                if (atdmVar.e()) {
                                }
                                atczVar = this;
                                z = z2;
                                ekhaVar3 = ekhaVar2;
                                break;
                            case 4:
                                atcsVar.f = Optional.of(atdmVar.b());
                                ekhaVar2 = ekhaVar3;
                                atdmVar.d();
                                if (atdmVar.e()) {
                                }
                                atczVar = this;
                                z = z2;
                                ekhaVar3 = ekhaVar2;
                                break;
                            case 5:
                                atcsVar.g = Optional.of(atdmVar.b());
                                ekhaVar2 = ekhaVar3;
                                atdmVar.d();
                                if (atdmVar.e()) {
                                }
                                atczVar = this;
                                z = z2;
                                ekhaVar3 = ekhaVar2;
                                break;
                            case 6:
                                atdmVar.c(atdmVar.b().equals("MD5"));
                                ekhaVar2 = ekhaVar3;
                                atdmVar.d();
                                if (atdmVar.e()) {
                                }
                                atczVar = this;
                                z = z2;
                                ekhaVar3 = ekhaVar2;
                                break;
                            default:
                                ekhaVar2 = ekhaVar3;
                                ((eksl) ((eksl) atdm.a.j()).h("com/google/android/apps/messaging/shared/chatapi/filetransfer/authentication/WwwAuthenticateHeader$WwwAuthenticateHeaderParser", "parse", 124, "WwwAuthenticateHeader.java")).t("Unrecognized parameter received while parsing %s header", "WWW-Authenticate");
                                atdmVar.d();
                                if (atdmVar.e()) {
                                }
                                atczVar = this;
                                z = z2;
                                ekhaVar3 = ekhaVar2;
                                break;
                        }
                    }
                    ekha ekhaVar4 = ekhaVar3;
                    boolean z3 = z;
                    String str8 = atcsVar.a;
                    if (str8 != null && (str = atcsVar.b) != null && (str2 = atcsVar.e) != null) {
                        atct atctVar = new atct(str8, str, atcsVar.c, atcsVar.d, str2, atcsVar.f, atcsVar.g);
                        String str9 = atctVar.a;
                        if (str9.isEmpty()) {
                            throw new atdh("Schema is required");
                        }
                        String str10 = atctVar.b;
                        if (str10.isEmpty()) {
                            throw new atdh("Realm is required");
                        }
                        String str11 = atctVar.d;
                        if (str11.isEmpty()) {
                            throw new atdh("Nonce is required");
                        }
                        if (!str9.equals("Digest")) {
                            Object[] objArr = new Object[2];
                            objArr[z3 ? 1 : 0] = "Digest";
                            objArr[1] = str9;
                            throw new atdh(String.format("Invalid authentication scheme. Expected %s, but got %s", objArr));
                        }
                        String str12 = (String) atctVar.c.orElse("");
                        String string = UUID.randomUUID().toString();
                        if (str12.contains("auth-int")) {
                            throw new atdh("Integrity protection (auth-int) is not implemented");
                        }
                        boolean zEquals = str12.equals("auth");
                        if (!zEquals && !str12.isEmpty()) {
                            ((eksl) ((eksl) atcw.a.j()).h("com/google/android/apps/messaging/shared/chatapi/filetransfer/authentication/DigestHeaderProvider", "createDigestHeaderValueWithResponse", 47, "DigestHeaderProvider.java")).t("Unrecognized qop value received: '%s'", str12);
                        }
                        String strA3 = atcw.a(str3, str10, str4);
                        String strA4 = atcw.a("GET", str6);
                        if (zEquals) {
                            String[] strArr = {strA3, str11, "00000001", string, str12, strA4};
                            str11 = str11;
                            strA = atcw.a(strArr);
                        } else {
                            strA = atcw.a(strA3, str11, strA4);
                        }
                        final StringBuilder sb = new StringBuilder("Digest");
                        sb.append(" username=");
                        sb.append(atcw.b(str3));
                        sb.append(", realm=");
                        sb.append(atcw.b(str10));
                        sb.append(", nonce=");
                        sb.append(atcw.b(str11));
                        sb.append(", uri=");
                        sb.append(atcw.b(str6));
                        sb.append(", response=");
                        sb.append(atcw.b(strA));
                        if (zEquals) {
                            sb.append(", qop=auth, nc=00000001, cnonce=");
                            sb.append(atcw.b(string));
                        }
                        atctVar.e.ifPresent(new Consumer() { // from class: atcv
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Consumer
                            /* renamed from: accept */
                            public final void z(Object obj) {
                                eksp ekspVar = atcw.a;
                                StringBuilder sb2 = sb;
                                sb2.append(", opaque=");
                                sb2.append(atcw.b((String) obj));
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                return Consumer$CC.$default$andThen(this, consumer);
                            }
                        });
                        ekhaVar = ekhaVar4;
                        ekhaVar.l("Authorization", sb.toString());
                    }
                    StringBuilder sb2 = new StringBuilder();
                    if (atcsVar.a == null) {
                        sb2.append(" schema");
                    }
                    if (atcsVar.b == null) {
                        sb2.append(" realm");
                    }
                    if (atcsVar.e == null) {
                        sb2.append(" nonce");
                    }
                    throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
                } catch (atdh e) {
                    e = e;
                    atbp atbpVarG = atbq.g();
                    atbpVarG.c(e);
                    return eijx.e(new atcp(atbpVarG.a()));
                }
            }
            ekhaVar = ekhaVar3;
            try {
                this.c++;
                return eijx.e(new atcq(ekhaVar.f()));
            } catch (atdh e2) {
                e = e2;
                atbp atbpVarG2 = atbq.g();
                atbpVarG2.c(e);
                return eijx.e(new atcp(atbpVarG2.a()));
            }
        } catch (atdh e3) {
            e = e3;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.atdd
    public final boolean b(UrlResponseInfo urlResponseInfo) {
        int httpStatusCode = urlResponseInfo.getHttpStatusCode();
        if (this.c == 1) {
            this.d = Optional.of(urlResponseInfo);
        }
        return this.c < 2 ? httpStatusCode == 401 : httpStatusCode != 200;
    }
}
