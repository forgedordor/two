package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import androidx.car.app.model.Alert;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class lcx {
    private final Context a;
    private final lcy b;
    private VelocityTracker c;
    private float d;
    private int e = -1;
    private int f = -1;
    private int g = -1;
    private final int[] h = {Alert.DURATION_SHOW_INDEFINITELY, 0};

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public lcx(Context context, lcy lcyVar) {
        this.a = context;
        this.b = lcyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Move duplicate insns, count: 1 to block B:68:0x0161 */
    /* JADX WARN: Removed duplicated region for block: B:65:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(MotionEvent motionEvent, int i) {
        int i2;
        int i3;
        int iA;
        int i4;
        int iB;
        int iA2;
        boolean z;
        float f;
        boolean z2;
        float axisVelocity;
        int i5;
        long j;
        float f2;
        float fA;
        float f3;
        boolean z3;
        float f4;
        int i6 = i;
        int source = motionEvent.getSource();
        int deviceId = motionEvent.getDeviceId();
        if (this.f == source && this.g == deviceId && this.e == i6) {
            z = false;
            i2 = 1;
            i3 = 0;
        } else {
            Context context = this.a;
            int[] iArr = this.h;
            final ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            int deviceId2 = motionEvent.getDeviceId();
            int source2 = motionEvent.getSource();
            i2 = 1;
            i3 = 0;
            if (Build.VERSION.SDK_INT >= 34) {
                iA = viewConfiguration.getScaledMinimumFlingVelocity(deviceId2, i6, source2);
            } else if (lfb.c(deviceId2, i6, source2)) {
                Resources resources = context.getResources();
                int iB2 = (source2 == 4194304 && i6 == 26) ? lfb.b(resources, "config_viewMinRotaryEncoderFlingVelocity", "dimen") : -1;
                viewConfiguration.getClass();
                iA = lfb.a(resources, iB2, new lcj() { // from class: lfa
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.lcj
                    public final Object a() {
                        return Integer.valueOf(viewConfiguration.getScaledMinimumFlingVelocity());
                    }
                }, Alert.DURATION_SHOW_INDEFINITELY);
            } else {
                iA = Integer.MAX_VALUE;
            }
            iArr[0] = iA;
            int deviceId3 = motionEvent.getDeviceId();
            int source3 = motionEvent.getSource();
            if (Build.VERSION.SDK_INT >= 34) {
                iA2 = viewConfiguration.getScaledMaximumFlingVelocity(deviceId3, i6, source3);
                i4 = i6;
            } else if (lfb.c(deviceId3, i6, source3)) {
                Resources resources2 = context.getResources();
                if (source3 == 4194304 && i6 == 26) {
                    iB = lfb.b(resources2, "config_viewMaxRotaryEncoderFlingVelocity", "dimen");
                    i4 = 26;
                } else {
                    i4 = i6;
                    iB = -1;
                }
                viewConfiguration.getClass();
                iA2 = lfb.a(resources2, iB, new lcj() { // from class: lez
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.lcj
                    public final Object a() {
                        return Integer.valueOf(viewConfiguration.getScaledMaximumFlingVelocity());
                    }
                }, Integer.MIN_VALUE);
            } else {
                i4 = i6;
                iA2 = Integer.MIN_VALUE;
            }
            iArr[1] = iA2;
            this.f = source;
            this.g = deviceId;
            this.e = i6;
            i6 = i4;
            z = true;
        }
        int[] iArr2 = this.h;
        if (iArr2[i3] == Integer.MAX_VALUE) {
            VelocityTracker velocityTracker = this.c;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.c = null;
                return;
            }
            return;
        }
        if (this.c == null) {
            this.c = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker2 = this.c;
        Map map = led.a;
        velocityTracker2.addMovement(motionEvent);
        int i7 = 20;
        float f5 = 0.0f;
        if (Build.VERSION.SDK_INT < 34 && motionEvent.getSource() == 4194304) {
            Map map2 = led.a;
            if (!map2.containsKey(velocityTracker2)) {
                map2.put(velocityTracker2, new lee());
            }
            lee leeVar = (lee) map2.get(velocityTracker2);
            long eventTime = motionEvent.getEventTime();
            int i8 = leeVar.d;
            if (i8 != 0 && eventTime - leeVar.b[leeVar.e] > 40) {
                leeVar.d = i3;
                leeVar.c = 0.0f;
                i8 = 0;
            }
            int i9 = (leeVar.e + 1) % 20;
            leeVar.e = i9;
            if (i8 != 20) {
                leeVar.d = i8 + 1;
            }
            leeVar.a[i9] = motionEvent.getAxisValue(26);
            leeVar.b[leeVar.e] = eventTime;
        }
        velocityTracker2.computeCurrentVelocity(1000, Float.MAX_VALUE);
        lee leeVarA = led.a(velocityTracker2);
        if (leeVarA != null) {
            int i10 = leeVarA.d;
            if (i10 < 2) {
                f2 = Float.MAX_VALUE;
                fA = 0.0f;
                f = 0.0f;
                z2 = z;
                f4 = fA * 1000.0f;
                leeVarA.c = f4;
                if (f4 < (-Math.abs(f2))) {
                    leeVarA.c = -Math.abs(f2);
                } else if (leeVarA.c > Math.abs(f2)) {
                    leeVarA.c = Math.abs(f2);
                }
            } else {
                int i11 = leeVarA.e;
                long[] jArr = leeVarA.b;
                long j2 = jArr[i11];
                int i12 = (i11 + 20) - (i10 - 1);
                while (true) {
                    i5 = i12 % 20;
                    j = jArr[i5];
                    if (j2 - j <= 100) {
                        break;
                    }
                    i12 = i5 + 1;
                    leeVarA.d--;
                }
                int i13 = leeVarA.d;
                if (i13 >= 2) {
                    if (i13 == 2) {
                        int i14 = (i5 + 1) % 20;
                        if (j != jArr[i14]) {
                            fA = leeVarA.a[i14] / (r6 - j);
                            f2 = Float.MAX_VALUE;
                            f = 0.0f;
                        }
                        z2 = z;
                        f4 = fA * 1000.0f;
                        leeVarA.c = f4;
                        if (f4 < (-Math.abs(f2))) {
                        }
                    } else {
                        f2 = Float.MAX_VALUE;
                        float fAbs = 0.0f;
                        int i15 = 0;
                        int i16 = 0;
                        while (i15 < leeVarA.d - 1) {
                            int i17 = i15 + i5;
                            int i18 = i17 % 20;
                            int i19 = (i17 + 1) % i7;
                            if (jArr[i19] != jArr[i18]) {
                                i16++;
                                float fA2 = lee.a(fAbs);
                                float f6 = leeVarA.a[i19];
                                long j3 = jArr[i19];
                                f3 = f5;
                                z3 = z;
                                float f7 = f6 / (j3 - r19);
                                fAbs += (f7 - fA2) * Math.abs(f7);
                                if (i16 == i2) {
                                    fAbs *= 0.5f;
                                }
                            } else {
                                f3 = f5;
                                z3 = z;
                            }
                            i15++;
                            z = z3;
                            f5 = f3;
                            i7 = 20;
                            i2 = 1;
                        }
                        f = f5;
                        z2 = z;
                        fA = lee.a(fAbs);
                        f4 = fA * 1000.0f;
                        leeVarA.c = f4;
                        if (f4 < (-Math.abs(f2))) {
                        }
                    }
                }
            }
        } else {
            f = 0.0f;
            z2 = z;
        }
        if (Build.VERSION.SDK_INT >= 34) {
            axisVelocity = velocityTracker2.getAxisVelocity(i6);
        } else {
            lee leeVarA2 = led.a(velocityTracker2);
            axisVelocity = (leeVarA2 == null || i6 != 26) ? f : leeVarA2.c;
        }
        lcy lcyVar = this.b;
        float fA3 = axisVelocity * lcyVar.a();
        float fSignum = Math.signum(fA3);
        if (z2 || (fSignum != Math.signum(this.d) && fSignum != f)) {
            lcyVar.b();
        }
        if (Math.abs(fA3) >= iArr2[0]) {
            float fMax = Math.max(-r3, Math.min(fA3, iArr2[1]));
            this.d = true != lcyVar.c(fMax) ? f : fMax;
        }
    }
}
