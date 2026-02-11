package defpackage;

import android.content.Context;
import android.text.TextUtils;
import j$.util.Optional;
import java.util.function.Supplier;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dgrc extends dgrh {
    public static final /* synthetic */ int a = 0;
    private static final dhip d = new dhip("RcsOtpSmsHandler");
    private Pattern e;
    private final deyo f;
    private final Context g;
    private final dgtg h;
    private final cebq i;
    private final Optional j;
    private final ckju k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dgrc(Context context, ckju ckjuVar, deyo deyoVar, dgtg dgtgVar, cebq cebqVar, Optional optional) {
        this.g = context;
        this.k = ckjuVar;
        this.f = deyoVar;
        this.h = dgtgVar;
        this.i = cebqVar;
        this.j = optional;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Pattern e() {
        String str;
        if (dfpi.z()) {
            Optional optional = this.j;
            str = optional.isPresent() ? this.i.c((String) optional.get()).j : null;
        } else {
            str = (String) dfaq.E().p().a();
        }
        if (TextUtils.isEmpty(str)) {
            dhja.c("Otp pattern not set", new Object[0]);
            return null;
        }
        try {
            return Pattern.compile(str);
        } catch (PatternSyntaxException e) {
            dhja.i(e, "Error parsing otp pattern [%s]", str);
            return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public final synchronized void a() {
        b(this.h.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dgrh
    public final synchronized void b(int i) {
        this.e = e();
        super.b(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005d A[PHI: r3
      0x005d: PHI (r3v2 java.util.regex.Pattern) = (r3v1 java.util.regex.Pattern), (r3v9 java.util.regex.Pattern) binds: [B:16:0x003b, B:18:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.dgrh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final boolean c(String str, int i, int i2) {
        if (str == null) {
            str = null;
            break;
        }
        if (!this.c) {
            Pattern patternE = this.e;
            if (patternE == null) {
                patternE = e();
                this.e = patternE;
                if (patternE == null) {
                    dhja.q("otp_pattern is null. Unable to search for OTP", new Object[0]);
                    this.f.u(this.g, new Supplier() { // from class: dgqz
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Supplier
                        public final Object get() {
                            int i3 = dgrc.a;
                            return ewrp.RCS_PROVISIONING_UNKNOWN_STATE;
                        }
                    }, null, 3, 0, null);
                } else {
                    if (patternE != null) {
                        Matcher matcher = patternE.matcher(str);
                        if (matcher.find()) {
                            dhja.c("Found otp_pattern match", new Object[0]);
                            for (int i3 = 1; i3 <= matcher.groupCount(); i3++) {
                                String strGroup = matcher.group(i3);
                                if (!TextUtils.isEmpty(strGroup)) {
                                    this.f.u(this.g, new Supplier() { // from class: dgra
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Supplier
                                        public final Object get() {
                                            int i4 = dgrc.a;
                                            return ewrp.RCS_PROVISIONING_UNKNOWN_STATE;
                                        }
                                    }, null, 6, i3, null);
                                    str = strGroup;
                                    break;
                                }
                            }
                        } else {
                            dhja.c("otp_pattern didn't find an OTP", new Object[0]);
                        }
                    }
                    this.f.u(this.g, new Supplier() { // from class: dgrb
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Supplier
                        public final Object get() {
                            int i4 = dgrc.a;
                            return ewrp.RCS_PROVISIONING_UNKNOWN_STATE;
                        }
                    }, null, 5, 0, null);
                }
                str = null;
                break;
            }
        } else {
            String[] strArr = b;
            for (int i4 = 0; i4 < 2; i4++) {
                if (str.endsWith(strArr[i4])) {
                    dhja.d(d, "ignoring SMS ends with reconfiguration suffix", new Object[0]);
                    str = null;
                    break;
                }
            }
            this.f.u(this.g, new Supplier() { // from class: dgqy
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Supplier
                public final Object get() {
                    int i5 = dgrc.a;
                    return ewrp.RCS_PROVISIONING_UNKNOWN_STATE;
                }
            }, null, 4, 0, null);
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        dhja.q("Received OTP SMS", new Object[0]);
        this.k.a.t(str, i, i2);
        return true;
    }
}
