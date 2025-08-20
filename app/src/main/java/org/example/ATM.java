package org.example;

/**
 * Банкомат.
 * Инициализируется набором купюр и умеет выдавать купюры для заданной суммы, либо отвечать отказом. 
 * При выдаче купюры списываются с баланса банкомата.
 * Допустимые номиналы: 50₽, 100₽, 500₽, 1000₽, 5000₽.
 * 10*50₽, 3*100₽, 10*500₽, 100 * 1000₽, 1000*5000₽.
 * <-------
 * 
 * 75 - запретить
 * 
 * charge(75) = null
 * 
 * 
 * charge(100) = 1:100
 *               2:50
 * выдача мелкими / крупными
 * 
 *  
 * Другие валюты и номиналы должны легко добавляться разработчиками в будущем.
 * Многопоточные сценарии могут быть добавлены позже (например резервирование).
 */

class ATM {
    public static final int nominals[] = new int[] {50, 100, 500, 1000, 5000};
    public int cur[] = new int[] {5, 4, 3, 2, 1};
    public int res[] = new int[] {0, 0, 0, 0, 0};

    boolean charge(int sum) {
        if (sum < nominals[0]) return false;
        int idx = cur.length-1;

        return chargeStep(sum, idx);
    }

    boolean chargeStep(int sum, int idx) {

        if (sum == 0) return true;
        
        int next = idx - 1;

        if (cur[idx]==0) {
            if (next<0) return false;
            return chargeStep(sum, next);
        }

        int ost = sum - nominals[idx];
        if (ost == 0) {
            res[idx]++;
            return true;
        }

        if (ost>0) {
            res[idx]++;
            return chargeStep(ost,idx);
        } else {
            if (next<0) return false;
            return chargeStep(sum, next);
        }
    
    }
}
