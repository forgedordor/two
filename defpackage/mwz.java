package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioProfile;
import android.media.AudioTrack;
import android.os.Build;
import android.provider.Settings;
import android.util.Pair;
import android.util.SparseArray;
import j$.util.Objects;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class mwz {
    static final ekgp b;
    private final SparseArray d = new SparseArray();
    private final int e;
    public static final mwz a = new mwz(ekgb.r(mwy.a));
    private static final ekgb c = ekgb.t(2, 5, 6);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        ekgi ekgiVar = new ekgi();
        ekgiVar.i(5, 6);
        ekgiVar.i(17, 6);
        ekgiVar.i(7, 6);
        ekgiVar.i(30, 10);
        ekgiVar.i(18, 6);
        ekgiVar.i(6, 8);
        ekgiVar.i(8, 8);
        ekgiVar.i(14, 8);
        b = ekgiVar.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public mwz(List list) {
        for (int i = 0; i < ((ekoe) list).c; i++) {
            mwy mwyVar = (mwy) list.get(i);
            this.d.put(mwyVar.b, mwyVar);
        }
        int iMax = 0;
        for (int i2 = 0; i2 < this.d.size(); i2++) {
            iMax = Math.max(iMax, ((mwy) this.d.valueAt(i2)).c);
        }
        this.e = iMax;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static mwz b(Context context, mac macVar, mxe mxeVar) {
        return c(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), macVar, mxeVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static mwz c(Context context, Intent intent, mac macVar, mxe mxeVar) {
        AudioManager audioManagerA = mdh.a(context);
        if (mxeVar == null) {
            mxe mxeVar2 = null;
            if (Build.VERSION.SDK_INT >= 33) {
                try {
                    List audioDevicesForAttributes = audioManagerA.getAudioDevicesForAttributes(macVar.a().a);
                    if (!audioDevicesForAttributes.isEmpty()) {
                        mxeVar2 = new mxe((AudioDeviceInfo) audioDevicesForAttributes.get(0));
                    }
                } catch (RuntimeException unused) {
                }
            }
            mxeVar = mxeVar2;
        }
        if (Build.VERSION.SDK_INT >= 33 && (mgb.ac(context) || mgb.W(context))) {
            List directProfilesForAttributes = audioManagerA.getDirectProfilesForAttributes(macVar.a().a);
            HashMap map = new HashMap();
            map.put(2, new HashSet(eonc.h(12)));
            for (int i = 0; i < directProfilesForAttributes.size(); i++) {
                AudioProfile audioProfileM = kvh$$ExternalSyntheticApiModelOutline1.m(directProfilesForAttributes.get(i));
                if (audioProfileM.getEncapsulationType() != 1) {
                    int format = audioProfileM.getFormat();
                    if (mgb.Y(format) || b.containsKey(Integer.valueOf(format))) {
                        Integer numValueOf = Integer.valueOf(format);
                        if (map.containsKey(numValueOf)) {
                            Set set = (Set) map.get(numValueOf);
                            mee.f(set);
                            set.addAll(eonc.h(audioProfileM.getChannelMasks()));
                        } else {
                            map.put(numValueOf, new HashSet(eonc.h(audioProfileM.getChannelMasks())));
                        }
                    }
                }
            }
            int i2 = ekgb.d;
            ekfw ekfwVar = new ekfw();
            for (Map.Entry entry : map.entrySet()) {
                ekfwVar.h(new mwy(((Integer) entry.getKey()).intValue(), (Set) entry.getValue()));
            }
            return new mwz(ekfwVar.g());
        }
        AudioDeviceInfo[] devices = mxeVar == null ? audioManagerA.getDevices(2) : new AudioDeviceInfo[]{mxeVar.a};
        ekhv ekhvVar = new ekhv();
        ekhvVar.h(8, 7);
        if (Build.VERSION.SDK_INT >= 31) {
            ekhvVar.h(26, 27);
        }
        if (Build.VERSION.SDK_INT >= 33) {
            ekhvVar.c(30);
        }
        ekhx ekhxVarG = ekhvVar.g();
        for (AudioDeviceInfo audioDeviceInfo : devices) {
            if (ekhxVarG.contains(Integer.valueOf(audioDeviceInfo.getType()))) {
                return a;
            }
        }
        ekhv ekhvVar2 = new ekhv();
        ekhvVar2.c(2);
        if (Build.VERSION.SDK_INT >= 29 && (mgb.ac(context) || mgb.W(context))) {
            int i3 = ekgb.d;
            ekfw ekfwVar2 = new ekfw();
            ekqg ekqgVarListIterator = b.keySet().listIterator();
            while (ekqgVarListIterator.hasNext()) {
                Integer num = (Integer) ekqgVarListIterator.next();
                int iIntValue = num.intValue();
                if (Build.VERSION.SDK_INT >= mgb.g(iIntValue) && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(iIntValue).setSampleRate(48000).build(), macVar.a().a)) {
                    ekfwVar2.h(num);
                }
            }
            ekfwVar2.h(2);
            ekhvVar2.j(ekfwVar2.g());
            return new mwz(f(eonc.j(ekhvVar2.g()), 10));
        }
        ContentResolver contentResolver = context.getContentResolver();
        boolean z = Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", 0) == 1;
        if ((z || d()) && Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
            ekhvVar2.j(c);
        }
        if (intent == null || z || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 1) {
            return new mwz(f(eonc.j(ekhvVar2.g()), 10));
        }
        int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
        if (intArrayExtra != null) {
            ekhvVar2.j(eonc.h(intArrayExtra));
        }
        return new mwz(f(eonc.j(ekhvVar2.g()), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean d() {
        return Build.MANUFACTURER.equals("Amazon") || Build.MANUFACTURER.equals("Xiaomi");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static ekgb f(int[] iArr, int i) {
        int i2 = ekgb.d;
        ekfw ekfwVar = new ekfw();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i3 : iArr) {
            ekfwVar.h(new mwy(i3, i));
        }
        return ekfwVar.g();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0036 A[PHI: r1
      0x0036: PHI (r1v3 int) = (r1v2 int), (r1v6 int) binds: [B:11:0x002a, B:14:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Pair a(mau mauVar, mac macVar) {
        String str = mauVar.o;
        mee.f(str);
        int iA = mbw.a(str, mauVar.k);
        ekgp ekgpVar = b;
        if (!ekgpVar.containsKey(Integer.valueOf(iA))) {
            return null;
        }
        int i = 6;
        if (iA != 18) {
            if (iA == 8) {
                if (e(8)) {
                    iA = 8;
                    if (iA == 30) {
                    }
                }
                iA = 7;
            } else if (iA == 30 && !e(30)) {
                iA = 7;
            }
        } else if (e(18)) {
            iA = 18;
            if (iA == 8) {
            }
        } else {
            iA = 6;
        }
        if (!e(iA)) {
            return null;
        }
        mwy mwyVar = (mwy) this.d.get(iA);
        mee.f(mwyVar);
        int iIntValue = mauVar.G;
        int i2 = 10;
        if (iIntValue == -1 || iA == 18) {
            int i3 = mauVar.H;
            if (i3 == -1) {
                i3 = 48000;
            }
            if (mwyVar.d != null) {
                iIntValue = mwyVar.c;
            } else {
                iIntValue = 0;
                if (Build.VERSION.SDK_INT >= 29) {
                    int i4 = mwyVar.b;
                    while (true) {
                        if (i2 <= 0) {
                            break;
                        }
                        int iH = mgb.h(i2);
                        if (iH != 0 && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i4).setSampleRate(i3).setChannelMask(iH).build(), macVar.a().a)) {
                            iIntValue = i2;
                            break;
                        }
                        i2--;
                    }
                } else {
                    Integer num = (Integer) ekgpVar.getOrDefault(Integer.valueOf(mwyVar.b), 0);
                    mee.f(num);
                    iIntValue = num.intValue();
                }
            }
        } else if (!str.equals("audio/vnd.dts.uhd;profile=p2") || Build.VERSION.SDK_INT >= 33) {
            ekhx ekhxVar = mwyVar.d;
            if (ekhxVar != null) {
                int iH2 = mgb.h(iIntValue);
                if (iH2 == 0 || !ekhxVar.contains(Integer.valueOf(iH2))) {
                    return null;
                }
            } else if (iIntValue > mwyVar.c) {
                return null;
            }
        } else if (iIntValue > 10) {
            return null;
        }
        if (Build.VERSION.SDK_INT > 28) {
            i = iIntValue;
        } else if (iIntValue == 7) {
            i = 8;
        } else if (iIntValue != 3 && iIntValue != 4 && iIntValue != 5) {
        }
        if (Build.VERSION.SDK_INT <= 26 && "fugu".equals(Build.DEVICE) && i == 1) {
            i = 2;
        }
        int iH3 = mgb.h(i);
        if (iH3 != 0) {
            return Pair.create(Integer.valueOf(iA), Integer.valueOf(iH3));
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean e(int i) {
        return mgb.U(this.d, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0047 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mwz)) {
            return false;
        }
        mwz mwzVar = (mwz) obj;
        SparseArray sparseArray = this.d;
        SparseArray sparseArray2 = mwzVar.d;
        String str = mgb.a;
        if (Build.VERSION.SDK_INT < 31) {
            int size = sparseArray.size();
            if (size == sparseArray2.size()) {
                for (int i = 0; i < size; i++) {
                    if (!Objects.equals(sparseArray.valueAt(i), sparseArray2.get(sparseArray.keyAt(i)))) {
                        break;
                    }
                }
                if (this.e != mwzVar.e) {
                    break;
                }
            }
        } else if (sparseArray.contentEquals(sparseArray2)) {
            if (this.e != mwzVar.e) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iContentHashCode;
        String str = mgb.a;
        int i = Build.VERSION.SDK_INT;
        SparseArray sparseArray = this.d;
        if (i >= 31) {
            iContentHashCode = sparseArray.contentHashCode();
        } else {
            int iKeyAt = 17;
            for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                iKeyAt = (((iKeyAt * 31) + sparseArray.keyAt(i2)) * 31) + Objects.hashCode(sparseArray.valueAt(i2));
            }
            iContentHashCode = iKeyAt;
        }
        return this.e + (iContentHashCode * 31);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.e + ", audioProfiles=" + this.d.toString() + "]";
    }
}
