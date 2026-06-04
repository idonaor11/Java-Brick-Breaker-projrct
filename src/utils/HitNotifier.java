package utils;

/**
 * The utils.HitNotifier interface should be implemented by objects that can be hit
 * and want to notify registered listeners when a hit occurs.
 */
public interface HitNotifier {

    /**
     * Adds the specified utils.HitListener to the list of listeners
     * that will be notified when a hit event occurs.
     * @param hl the utils.HitListener to add
     */
    void addHitListener(HitListener hl);

    /**
     * Removes the specified utils.HitListener from the list of listeners
     * so it will no longer be notified of hit events.
     * @param hl the utils.HitListener to remove
     */
    void removeHitListener(HitListener hl);
}

