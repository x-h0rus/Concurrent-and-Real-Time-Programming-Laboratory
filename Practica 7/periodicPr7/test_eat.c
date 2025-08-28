#include "eat.h"
#include <time.h>
#include <stdio.h>
#include "timespec_operations.h"

int main()
{
    int err;
    //clockid_t clock_id;
    struct timespec time_to_eat;
    struct timespec begin, end;

    printf("Test for EAT function\n");

    time_to_eat.tv_sec = 5;
    time_to_eat.tv_nsec = 123456789;
    err  =clock_gettime(CLOCK_THREAD_CPUTIME_ID, &begin);
    eat(&time_to_eat);
    err = clock_gettime(CLOCK_THREAD_CPUTIME_ID, &end);

    decr_timespec(&end, &begin);
    printf("Time eated: %d secs %d nanosecs\n",
           time_to_eat.tv_sec, time_to_eat.tv_nsec);
    printf("Time measured: %d secs %d nanosecs\n",
           end.tv_sec, end.tv_nsec);

    printf("THE END\n");

    return 0;
}
