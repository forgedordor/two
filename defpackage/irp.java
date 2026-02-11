package defpackage;

import android.os.Build;
import android.util.SparseBooleanArray;
import android.util.SparseLongArray;
import android.view.MotionEvent;
import androidx.car.app.model.Alert;
import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class irp {
    private long a;
    private final SparseLongArray b = new SparseLongArray();
    private final SparseBooleanArray c = new SparseBooleanArray();
    private final List d = new ArrayList();
    private int e = -1;
    private int f = -1;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0216  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ish a(MotionEvent motionEvent, itb itbVar) {
        long j;
        boolean z;
        int i;
        int i2;
        long j2;
        boolean z2;
        boolean z3;
        List list;
        long jValueAt;
        float f;
        long j3;
        long jH;
        long jFloatToRawIntBits;
        long jI;
        int toolType;
        int i3;
        int historySize;
        int i4;
        char c;
        char c2;
        long jFloatToRawIntBits2;
        char c3;
        int i5;
        int actionMasked = motionEvent.getActionMasked();
        int i6 = 3;
        if (actionMasked != 3) {
            int i7 = 4;
            if (actionMasked != 4) {
                if (motionEvent.getPointerCount() == 1) {
                    int toolType2 = motionEvent.getToolType(0);
                    int source = motionEvent.getSource();
                    if (toolType2 != this.e || source != this.f) {
                        this.e = toolType2;
                        this.f = source;
                        this.c.clear();
                        this.b.clear();
                    }
                }
                int actionMasked2 = motionEvent.getActionMasked();
                if (actionMasked2 == 0 || actionMasked2 == 5) {
                    j = 1;
                    int actionIndex = motionEvent.getActionIndex();
                    int pointerId = motionEvent.getPointerId(actionIndex);
                    SparseLongArray sparseLongArray = this.b;
                    if (sparseLongArray.indexOfKey(pointerId) < 0) {
                        long j4 = this.a;
                        this.a = j4 + 1;
                        sparseLongArray.put(pointerId, j4);
                        if (motionEvent.getToolType(actionIndex) == 3) {
                            this.c.put(pointerId, true);
                        }
                    }
                } else if (actionMasked2 != 9) {
                    j = 1;
                } else {
                    int pointerId2 = motionEvent.getPointerId(0);
                    SparseLongArray sparseLongArray2 = this.b;
                    if (sparseLongArray2.indexOfKey(pointerId2) < 0) {
                        long j5 = this.a;
                        j = 1;
                        this.a = j5 + 1;
                        sparseLongArray2.put(pointerId2, j5);
                    }
                }
                if (actionMasked == 9 || actionMasked == 7) {
                    z = true;
                } else if (actionMasked == 10) {
                    actionMasked = 10;
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    i = 1;
                    this.c.put(motionEvent.getPointerId(motionEvent.getActionIndex()), true);
                } else {
                    i = 1;
                }
                int actionIndex2 = actionMasked != i ? actionMasked != 6 ? -1 : motionEvent.getActionIndex() : 0;
                List list2 = this.d;
                list2.clear();
                int pointerCount = motionEvent.getPointerCount();
                int i8 = 0;
                while (i8 < pointerCount) {
                    if (z || i8 == actionIndex2 || (actionMasked == 8 && motionEvent.getButtonState() == 0)) {
                        j2 = j;
                        z2 = false;
                    } else {
                        j2 = j;
                        z2 = true;
                    }
                    int pointerId3 = motionEvent.getPointerId(i8);
                    SparseLongArray sparseLongArray3 = this.b;
                    int iIndexOfKey = sparseLongArray3.indexOfKey(pointerId3);
                    if (iIndexOfKey >= 0) {
                        z3 = z;
                        list = list2;
                        jValueAt = sparseLongArray3.valueAt(iIndexOfKey);
                    } else {
                        z3 = z;
                        long j6 = this.a;
                        list = list2;
                        this.a = j6 + j2;
                        sparseLongArray3.put(pointerId3, j6);
                        jValueAt = j6;
                    }
                    float pressure = motionEvent.getPressure(i8);
                    char c4 = ' ';
                    long jFloatToRawIntBits3 = (Float.floatToRawIntBits(motionEvent.getY(i8)) & 4294967295L) | (Float.floatToRawIntBits(motionEvent.getX(i8)) << 32);
                    long j7 = ihs.j(jFloatToRawIntBits3, 0.0f, i6);
                    if (i8 == 0) {
                        f = 0.0f;
                        jFloatToRawIntBits = (Float.floatToRawIntBits(motionEvent.getRawY()) & 4294967295L) | (Float.floatToRawIntBits(motionEvent.getRawX()) << 32);
                        jI = itbVar.i(jFloatToRawIntBits);
                    } else {
                        f = 0.0f;
                        if (Build.VERSION.SDK_INT >= 29) {
                            jFloatToRawIntBits = (Float.floatToRawIntBits(motionEvent.getRawY(i8)) & 4294967295L) | (Float.floatToRawIntBits(motionEvent.getRawX(i8)) << 32);
                            jI = itbVar.i(jFloatToRawIntBits);
                        } else {
                            j3 = jFloatToRawIntBits3;
                            jH = itbVar.h(jFloatToRawIntBits3);
                            toolType = motionEvent.getToolType(i8);
                            if (toolType == 0) {
                                i3 = 0;
                            } else if (toolType == 1) {
                                i3 = 1;
                            } else if (toolType == 2) {
                                i3 = i6;
                            } else if (toolType == i6) {
                                i3 = 2;
                            } else if (toolType == i7) {
                                i3 = i7;
                            }
                            ArrayList arrayList = new ArrayList(motionEvent.getHistorySize());
                            historySize = motionEvent.getHistorySize();
                            i4 = 0;
                            while (i4 < historySize) {
                                float historicalX = motionEvent.getHistoricalX(i8, i4);
                                float historicalY = motionEvent.getHistoricalY(i8, i4);
                                if ((Float.floatToRawIntBits(historicalX) & Alert.DURATION_SHOW_INDEFINITELY) >= 2139095040 || (Float.floatToRawIntBits(historicalY) & Alert.DURATION_SHOW_INDEFINITELY) >= 2139095040) {
                                    c3 = c4;
                                    i5 = i8;
                                } else {
                                    long jFloatToRawIntBits4 = Float.floatToRawIntBits(historicalX);
                                    int iFloatToRawIntBits = Float.floatToRawIntBits(historicalY);
                                    c3 = c4;
                                    i5 = i8;
                                    long j8 = (jFloatToRawIntBits4 << c3) | (iFloatToRawIntBits & 4294967295L);
                                    arrayList.add(new irg(motionEvent.getHistoricalEventTime(i4), j8, j8));
                                }
                                i4++;
                                c4 = c3;
                                i8 = i5;
                            }
                            char c5 = c4;
                            int i9 = i8;
                            if (motionEvent.getActionMasked() != 8) {
                                c2 = '\n';
                                c = '\t';
                                jFloatToRawIntBits2 = (Float.floatToRawIntBits(motionEvent.getAxisValue(10)) << c5) | (Float.floatToRawIntBits((-motionEvent.getAxisValue(9)) + f) & 4294967295L);
                            } else {
                                c = '\t';
                                c2 = '\n';
                                jFloatToRawIntBits2 = 0;
                            }
                            List list3 = list;
                            list3.add(new isj(jValueAt, motionEvent.getEventTime(), jH, j3, z2, pressure, i3, this.c.get(motionEvent.getPointerId(i9), false), arrayList, jFloatToRawIntBits2, j7));
                            i8 = i9 + 1;
                            list2 = list3;
                            j = j2;
                            z = z3;
                            i6 = 3;
                            i7 = 4;
                        }
                    }
                    jH = jFloatToRawIntBits;
                    j3 = jI;
                    toolType = motionEvent.getToolType(i8);
                    if (toolType == 0) {
                    }
                    ArrayList arrayList2 = new ArrayList(motionEvent.getHistorySize());
                    historySize = motionEvent.getHistorySize();
                    i4 = 0;
                    while (i4 < historySize) {
                    }
                    char c52 = c4;
                    int i92 = i8;
                    if (motionEvent.getActionMasked() != 8) {
                    }
                    List list32 = list;
                    list32.add(new isj(jValueAt, motionEvent.getEventTime(), jH, j3, z2, pressure, i3, this.c.get(motionEvent.getPointerId(i92), false), arrayList2, jFloatToRawIntBits2, j7));
                    i8 = i92 + 1;
                    list2 = list32;
                    j = j2;
                    z = z3;
                    i6 = 3;
                    i7 = 4;
                }
                List list4 = list2;
                int actionMasked3 = motionEvent.getActionMasked();
                if (actionMasked3 == 1 || actionMasked3 == 6) {
                    int pointerId4 = motionEvent.getPointerId(motionEvent.getActionIndex());
                    SparseBooleanArray sparseBooleanArray = this.c;
                    i2 = 0;
                    if (!sparseBooleanArray.get(pointerId4, false)) {
                        this.b.delete(pointerId4);
                        sparseBooleanArray.delete(pointerId4);
                    }
                } else {
                    i2 = 0;
                }
                SparseLongArray sparseLongArray4 = this.b;
                if (sparseLongArray4.size() > motionEvent.getPointerCount()) {
                    for (int size = sparseLongArray4.size() - 1; size >= 0; size--) {
                        int iKeyAt = sparseLongArray4.keyAt(size);
                        int pointerCount2 = motionEvent.getPointerCount();
                        int i10 = i2;
                        while (true) {
                            if (i10 >= pointerCount2) {
                                sparseLongArray4.removeAt(size);
                                this.c.delete(iKeyAt);
                                break;
                            }
                            if (motionEvent.getPointerId(i10) == iKeyAt) {
                                break;
                            }
                            i10++;
                        }
                    }
                }
                motionEvent.getEventTime();
                return new ish(list4, motionEvent);
            }
        }
        this.b.clear();
        this.c.clear();
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(int i) {
        this.c.delete(i);
        this.b.delete(i);
    }
}
