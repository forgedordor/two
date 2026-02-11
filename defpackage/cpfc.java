package defpackage;

import android.text.TextUtils;
import androidx.car.app.hardware.info.EnergyProfile;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cpfc {
    public static final cczi a = cdag.h(cdag.b, "otp_allow_from_contact", true);
    private final ekrg b = ekrg.c("com/google/android/apps/messaging/shared/util/OtpMessageAnnotator");
    private byte[] c = new byte[0];
    private List d = new ArrayList();
    private final Object e = new Object();
    private final fcsu f;
    private final ajhd g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cpfc(fcsu fcsuVar, ajhd ajhdVar) {
        this.f = fcsuVar;
        this.g = ajhdVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ezds a(MessageCoreData messageCoreData) {
        return b(messageCoreData, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0128 A[Catch: all -> 0x01d6, TryCatch #1 {all -> 0x01d6, blocks: (B:3:0x0008, B:5:0x000f, B:8:0x0018, B:11:0x0024, B:12:0x0026, B:15:0x002f, B:17:0x0042, B:22:0x0050, B:42:0x0128, B:44:0x014a, B:46:0x015e, B:48:0x0164, B:50:0x01bc, B:52:0x01ca, B:25:0x005a, B:26:0x005e, B:28:0x0064, B:38:0x009c, B:40:0x00a6, B:31:0x0078, B:33:0x0082, B:36:0x008d, B:57:0x01d5, B:13:0x0027, B:14:0x002e), top: B:66:0x0008, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x009c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x005e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ezds b(MessageCoreData messageCoreData, boolean z) {
        ArrayList<ejmd> arrayList;
        ejwj ejwjVar;
        ejwj ejwjVar2;
        eieu eieuVarK = eiiy.k("OtpMessageAnnotator#annotate");
        try {
            ezds ezdsVar = null;
            if (messageCoreData.d() == 0 || messageCoreData.d() == 3) {
                String strAA = messageCoreData.aA();
                if (!TextUtils.isEmpty(strAA)) {
                    synchronized (this.e) {
                        arrayList = new ArrayList(this.d);
                    }
                    ParticipantsTable.BindData bindDataB = ((bbca) this.f.b()).b(messageCoreData.aB());
                    boolean z2 = bindDataB == null || TextUtils.isEmpty(bindDataB.S());
                    if (ejwk.c(strAA)) {
                        ejwjVar2 = null;
                        if (ejwjVar2 != null) {
                            ekrw ekrwVarH = this.b.h();
                            ekrwVarH.X(eksq.a, "BugleOtp");
                            ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/util/OtpMessageAnnotator", "annotate", 169, "OtpMessageAnnotator.java")).q("Matched");
                            if (!z) {
                                ajhd ajhdVar = this.g;
                                elqk elqkVar = (elqk) elql.a.createBuilder();
                                elih elihVar = (elih) elij.a.createBuilder();
                                int iQ = bindDataB != null ? bbbd.q(bindDataB) : 1;
                                elihVar.copyOnWrite();
                                elij elijVar = (elij) elihVar.instance;
                                elijVar.d = iQ - 1;
                                elijVar.b |= 2;
                                elihVar.copyOnWrite();
                                elij elijVar2 = (elij) elihVar.instance;
                                elijVar2.b |= 4;
                                elijVar2.e = !z2;
                                eyzy eyzyVar = eyzy.OTP;
                                elihVar.copyOnWrite();
                                elij elijVar3 = (elij) elihVar.instance;
                                elijVar3.c = eyzyVar.a();
                                elijVar3.b |= 1;
                                elihVar.copyOnWrite();
                                elij elijVar4 = (elij) elihVar.instance;
                                elql elqlVar = (elql) elqkVar.build();
                                elqlVar.getClass();
                                elijVar4.f = elqlVar;
                                elijVar4.b |= 8;
                                ajhdVar.x(messageCoreData, (elij) elihVar.build());
                            }
                            if (z2 || ((Boolean) a.e()).booleanValue()) {
                                ezdsVar = (ezds) ejwjVar2.a;
                            }
                        }
                    } else {
                        for (ejmd ejmdVar : arrayList) {
                            Pattern pattern = ejmdVar.a;
                            Matcher matcher = pattern.matcher(strAA);
                            if (matcher.find()) {
                                String strGroup = matcher.group(ejmdVar.c);
                                Pattern pattern2 = ejmdVar.b;
                                if (pattern2 == null || pattern2.matcher(strGroup).matches()) {
                                    ejwjVar = new ejwj(strGroup, Integer.valueOf(matcher.start()));
                                    if (ejwjVar != null) {
                                    }
                                } else {
                                    ejwjVar = null;
                                    if (ejwjVar != null) {
                                    }
                                }
                            } else {
                                ejwjVar = null;
                                if (ejwjVar != null) {
                                    String str = (String) ejwjVar.a;
                                    if (!str.isEmpty()) {
                                        String strReplaceAll = str.replaceAll("[\\s_-]", "");
                                        int iIntValue = ((Integer) ejwjVar.b).intValue();
                                        ezdr ezdrVar = (ezdr) ezds.a.createBuilder();
                                        ezdrVar.copyOnWrite();
                                        ((ezds) ezdrVar.instance).h = iIntValue;
                                        int length = iIntValue + str.length();
                                        ezdrVar.copyOnWrite();
                                        ((ezds) ezdrVar.instance).i = length;
                                        eyzy eyzyVar2 = eyzy.OTP;
                                        ezdrVar.copyOnWrite();
                                        ((ezds) ezdrVar.instance).e = eyzyVar2.a();
                                        ezdrVar.copyOnWrite();
                                        ((ezds) ezdrVar.instance).f = "OTP";
                                        ezeh ezehVar = (ezeh) ezei.a.createBuilder();
                                        ezehVar.copyOnWrite();
                                        ezei ezeiVar = (ezei) ezehVar.instance;
                                        strReplaceAll.getClass();
                                        ezeiVar.b = strReplaceAll;
                                        ezdrVar.copyOnWrite();
                                        ezds ezdsVar2 = (ezds) ezdrVar.instance;
                                        ezei ezeiVar2 = (ezei) ezehVar.build();
                                        ezeiVar2.getClass();
                                        ezdsVar2.d = ezeiVar2;
                                        ezdsVar2.c = 2;
                                        ejwjVar2 = new ejwj((ezds) ezdrVar.build(), pattern.pattern());
                                        break;
                                    }
                                }
                            }
                        }
                        ejwjVar2 = null;
                        if (ejwjVar2 != null) {
                        }
                    }
                }
            }
            eieuVarK.close();
            return ezdsVar;
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE, MOVE_EXCEPTION, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean c(byte[] bArr) {
        boolean z;
        boolean z2;
        ArrayList arrayList;
        eieu eieuVarK = eiiy.k("OtpMessageAnnotator#refreshGrammar");
        try {
            Object obj = this.e;
            synchronized (obj) {
                z = false;
                if (bArr != null) {
                    try {
                        z2 = bArr.length == 0;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                Boolean.valueOf(z2).getClass();
                if (z2) {
                    ekrw ekrwVarJ = this.b.j();
                    ekrwVarJ.X(eksq.a, "BugleOtp");
                    ((ekrd) ((ekrd) ekrwVarJ).h("com/google/android/apps/messaging/shared/util/OtpMessageAnnotator", "refreshGrammar", 87, "OtpMessageAnnotator.java")).q("Serialized patterns are empty. Resetting OTP patterns.");
                    synchronized (obj) {
                        this.c = new byte[0];
                        this.d = new ArrayList();
                    }
                } else if (Arrays.equals(this.c, bArr)) {
                    ekrw ekrwVarF = this.b.f();
                    ekrwVarF.X(eksq.a, "BugleOtp");
                    ((ekrd) ((ekrd) ekrwVarF).h("com/google/android/apps/messaging/shared/util/OtpMessageAnnotator", "refreshGrammar", 93, "OtpMessageAnnotator.java")).q("No change in OTP patterns.");
                    z = true;
                } else {
                    try {
                        try {
                            eieuVarK = eiiy.k("OtpMessageAnnotator#parseGrammar");
                            try {
                                if (bArr.length == 0) {
                                    arrayList = new ArrayList();
                                } else {
                                    ejgp ejgpVar = (ejgp) evsn.parseFrom(ejgp.a, bArr, evrr.a());
                                    ArrayList arrayList2 = new ArrayList();
                                    for (ejgr ejgrVar : ejgpVar.b) {
                                        ejmd ejmdVar = new ejmd(ejgrVar);
                                        int i = ejmdVar.c;
                                        if (i <= 0 || i > ejmdVar.a.matcher("").groupCount()) {
                                            throw new IndexOutOfBoundsException("Part " + ejgrVar.c + " is out of capture group bounds.");
                                        }
                                        arrayList2.add(ejmdVar);
                                    }
                                    arrayList = arrayList2;
                                }
                                eieuVarK.close();
                                ekrw ekrwVarH = this.b.h();
                                ekrwVarH.X(eksq.a, "BugleOtp");
                                ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/util/OtpMessageAnnotator", "refreshGrammar", 112, "OtpMessageAnnotator.java")).q("OTP patterns refreshed.");
                                this.c = bArr;
                                this.d = arrayList;
                                z = !arrayList.isEmpty();
                            } finally {
                            }
                        } catch (evtj e) {
                            ekrw ekrwVarI = this.b.i();
                            ekrwVarI.X(eksq.a, "BugleOtp");
                            ((ekrd) ((ekrd) ((ekrd) ekrwVarI).g(e)).h("com/google/android/apps/messaging/shared/util/OtpMessageAnnotator", "refreshGrammar", EnergyProfile.EVCONNECTOR_TYPE_OTHER, "OtpMessageAnnotator.java")).q("Invalid OTPGrammarConfig. Cannot deserialize the otp grammar.");
                            z = !this.d.isEmpty();
                        }
                    } catch (IndexOutOfBoundsException e2) {
                        ekrw ekrwVarI2 = this.b.i();
                        ekrwVarI2.X(eksq.a, "BugleOtp");
                        ((ekrd) ((ekrd) ((ekrd) ekrwVarI2).g(e2)).h("com/google/android/apps/messaging/shared/util/OtpMessageAnnotator", "refreshGrammar", 105, "OtpMessageAnnotator.java")).q("Capture group out of bounds.");
                        z = !this.d.isEmpty();
                    } catch (PatternSyntaxException e3) {
                        ekrw ekrwVarI3 = this.b.i();
                        ekrwVarI3.X(eksq.a, "BugleOtp");
                        ((ekrd) ((ekrd) ((ekrd) ekrwVarI3).g(e3)).h("com/google/android/apps/messaging/shared/util/OtpMessageAnnotator", "refreshGrammar", 108, "OtpMessageAnnotator.java")).t("Part %s is not a valid regex.", e3.getPattern());
                        z = !this.d.isEmpty();
                    }
                }
            }
            eieuVarK.close();
            return z;
        } finally {
        }
    }
}
