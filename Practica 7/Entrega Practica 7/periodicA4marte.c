#include <stdlib.h>
#include <stdio.h>
#include <time.h>
#include <pthread.h>
#include <unistd.h>
#include <string.h>
#include "timespec_operations.h"
#include "eat.h"

static struct timespec initial_time;

//Creamos variables de estructuras globales para poder comparar
//los tiempos de respuesta

static struct timespec tiempoRespuesta1 = {0,0};
static struct timespec tiempoRespuesta2 = {0,0};
static struct timespec tiempoRespuesta3 = {0,0};
static struct timespec tiempoRespuesta4 = {0,0};

// Structure containing the parameters of each periodic thread
struct periodic_data {
  struct timespec period; // period
  struct timespec wcet;   // worst case execution time
  int id;                 // thread identifier
};

// Show a message with the relative elapsed time, and response_time
void report (char * message, int id, struct timespec *response_time) {
  struct timespec now;
  clock_gettime(CLOCK_MONOTONIC,&now);
  decr_timespec(&now,&initial_time);
  printf("%3.3f - %s - %d",(double) (now.tv_sec+
     now.tv_nsec/1.0e9),message,id);
  if (response_time==NULL) {
    printf("\n");
  } else {
    printf(" - %3.3f\n",(double) (response_time->tv_sec+
                  response_time->tv_nsec/1.0e9));
  }
}

// Periodic thread using nanosleep
void * periodic1 (void *arg)
{
  struct periodic_data my_data;
  struct timespec next_time;
  struct timespec response_time;
  int err;

  // set the thread's data
  my_data.period.tv_sec =1;
  my_data.period.tv_nsec=500000000;
  my_data.wcet.tv_sec =0;
  my_data.wcet.tv_nsec=450000000;
  my_data.id=1;

  // read the initial time
  clock_gettime(CLOCK_MONOTONIC, &next_time);

  // infinite loop where periodic work is done
  while (1) {
    // periodic work
    report ("Start thread ",my_data.id,NULL);
    eat(&(my_data.wcet)); // this simulates useful work
    clock_gettime(CLOCK_MONOTONIC, &response_time);
    decr_timespec(&response_time,&next_time);
    report ("End   thread ",my_data.id,&response_time);


    //Comparamos los tiempos de respuesta
    if(smaller_timespec(&tiempoRespuesta1, &response_time)){
        tiempoRespuesta1 = response_time;
    }

    // wait for next period
    incr_timespec(&next_time,&(my_data.period));
    if ((err=clock_nanosleep(CLOCK_MONOTONIC,TIMER_ABSTIME,
                             &next_time,NULL))!=0)
      {
        printf("Error in clock_nanosleep: %s\n",strerror(err));
        pthread_exit(NULL);
      }
  }
}

// Periodic thread using nanosleep
void * periodic2 (void *arg)
{
  struct periodic_data my_data;
  struct timespec next_time;
  struct timespec response_time;
  int err;

  // set the thread's data
  my_data.period.tv_sec =3;
  my_data.period.tv_nsec=500000000;
  my_data.wcet.tv_sec =0;
  my_data.wcet.tv_nsec=900000000;
  my_data.id=2;

  // read the initial time
  clock_gettime(CLOCK_MONOTONIC, &next_time);

  // infinite loop where periodic work is done
  while (1) {
    // periodic work
    report ("Start thread ",my_data.id,NULL);
    eat(&(my_data.wcet)); // this simulates useful work
    clock_gettime(CLOCK_MONOTONIC, &response_time);
    decr_timespec(&response_time,&next_time);
    report ("End   thread ",my_data.id,&response_time);

    //Comparamos los tiempos de respuesta
    if(smaller_timespec(&tiempoRespuesta2, &response_time)){
        tiempoRespuesta2 = response_time;
    }

    // wait for next period
    incr_timespec(&next_time,&(my_data.period));
    if ((err=clock_nanosleep(CLOCK_MONOTONIC,TIMER_ABSTIME,
                             &next_time,NULL))!=0)
      {
        printf("Error in clock_nanosleep: %s\n",strerror(err));
        pthread_exit(NULL);
      }
  }
}

// Periodic thread using nanosleep
void * periodic3 (void *arg)
{
  struct periodic_data my_data;
  struct timespec next_time;
  struct timespec response_time;
  int err;

  // set the thread's data
  my_data.period.tv_sec =12;
  my_data.period.tv_nsec=0;
  my_data.wcet.tv_sec =3;
  my_data.wcet.tv_nsec=300000000;
  my_data.id=3;

  // read the initial time
  clock_gettime(CLOCK_MONOTONIC, &next_time);

  // infinite loop where periodic work is done
  while (1) {
    // periodic work
    report ("Start thread ",my_data.id,NULL);
    eat(&(my_data.wcet)); // this simulates useful work
    clock_gettime(CLOCK_MONOTONIC, &response_time);
    decr_timespec(&response_time,&next_time);
    report ("End   thread ",my_data.id,&response_time);

    //Comparamos los tiempos de respuesta
    if(smaller_timespec(&tiempoRespuesta3, &response_time)){
        tiempoRespuesta3 = response_time;
    }

    // wait for next period
    incr_timespec(&next_time,&(my_data.period));
    if ((err=clock_nanosleep(CLOCK_MONOTONIC,TIMER_ABSTIME,
                             &next_time,NULL))!=0)
      {
        printf("Error in clock_nanosleep: %s\n",strerror(err));
        pthread_exit(NULL);
      }
  }
}

// Periodic thread using nanosleep
void * periodic4 (void *arg)
{
  struct periodic_data my_data;
  struct timespec next_time;
  struct timespec response_time;
  int err;

  // set the thread's data
  my_data.period.tv_sec =50;
  my_data.period.tv_nsec=0;
  my_data.wcet.tv_sec =6;
  my_data.wcet.tv_nsec=600000000;
  my_data.id=4;

  // read the initial time
  clock_gettime(CLOCK_MONOTONIC, &next_time);

  // infinite loop where periodic work is done
  while (1) {
    // periodic work
    report ("Start thread ",my_data.id,NULL);
    eat(&(my_data.wcet)); // this simulates useful work
    clock_gettime(CLOCK_MONOTONIC, &response_time);
    decr_timespec(&response_time,&next_time);
    report ("End   thread ",my_data.id,&response_time);

    //Comparamos los tiempos de respuesta
    if(smaller_timespec(&tiempoRespuesta4, &response_time)){
        tiempoRespuesta4 = response_time;
    }

    // wait for next period
    incr_timespec(&next_time,&(my_data.period));
    if ((err=clock_nanosleep(CLOCK_MONOTONIC,TIMER_ABSTIME,
                             &next_time,NULL))!=0)
      {
        printf("Error in clock_nanosleep: %s\n",strerror(err));
        pthread_exit(NULL);
      }
  }
}

// Main program that creates two periodic threads
int main ()
{
  pthread_t t1,t2,t3,t4;
  struct sched_param sch_param;
  pthread_attr_t attr;

  // Read the initial time for use by the report function
  clock_gettime(CLOCK_MONOTONIC,&initial_time);

  // Set the priority of the main program to max_prio-1
  sch_param.sched_priority =
    (sched_get_priority_max(SCHED_FIFO)-1);
  if (pthread_setschedparam(pthread_self(),SCHED_FIFO,&sch_param) !=0)
    {
      printf("Error while setting main thread's priority\n");
      exit(1);
    }

  // Create the thread attributes object
  if (pthread_attr_init (&attr) != 0)
    {
      printf("Error while initializing attributes\n");
      exit(1);
    }


  // Set thread attributes

  // Never forget the inheritsched attribute
  // Otherwise the scheduling attributes are not used
  if (pthread_attr_setinheritsched
      (&attr,PTHREAD_EXPLICIT_SCHED) != 0)
    {
      printf("Error in inheritsched attribute\n");
      exit(1);
    }

  // Thread is created dettached
  if (pthread_attr_setdetachstate
      (&attr,PTHREAD_CREATE_DETACHED) != 0)
    {
      printf("Error in detachstate attribute\n");
      exit(1);
    }

  // The scheduling policy is fixed-priorities, with
  // FIFO ordering for threads of the same priority
  if (pthread_attr_setschedpolicy
      (&attr, SCHED_FIFO) != 0)
    {
      printf("Error in schedpolicy attribute\n");
      exit(1);
    }

  // Set the priority of thread 1 to min_prio+5
  sch_param.sched_priority =
    (sched_get_priority_min(SCHED_FIFO)+5);
  if (pthread_attr_setschedparam (&attr,&sch_param) != 0)
    {
      printf("Error en atributo schedparam\n");
      exit(1);
    }

  // create thread 1 with the attributes specified in attr
  if (pthread_create (&t1,&attr,periodic1,NULL) != 0) {
    printf("Error en creacion de thread 1\n");
  }

  // Set the priority of thread 2 to min_prio+4
  // the other attributes remain the same
  sch_param.sched_priority =
    (sched_get_priority_min(SCHED_FIFO)+4);
  if (pthread_attr_setschedparam (&attr,&sch_param) != 0)
    {
      printf("Error in schedparam attribute\n");
      exit(1);
    }

  // create thread 2
  if (pthread_create (&t2,&attr,periodic2,NULL) != 0) {
    printf("Error en creacion de thread 2\n");
  }

  // Set the priority of thread 3 to min_prio+3
  // the other attributes remain the same
  sch_param.sched_priority =
    (sched_get_priority_min(SCHED_FIFO)+3);
  if (pthread_attr_setschedparam (&attr,&sch_param) != 0)
    {
      printf("Error in schedparam attribute\n");
      exit(1);
    }

  // create thread 3
  if (pthread_create (&t3,&attr,periodic3,NULL) != 0) {
    printf("Error en creacion de thread 3\n");
  }

   // Set the priority of thread 4 to min_prio+2
  // the other attributes remain the same
  sch_param.sched_priority =
    (sched_get_priority_min(SCHED_FIFO)+2);
  if (pthread_attr_setschedparam (&attr,&sch_param) != 0)
    {
      printf("Error in schedparam attribute\n");
      exit(1);
    }

  // create thread 4
  if (pthread_create (&t4,&attr,periodic4,NULL) != 0) {
    printf("Error en creacion de thread 4\n");
  }


  // let the threads execute for a while and then exit the process
   while (1) {
      sleep(10);
      report ("Peor tiempo de respuesta thread 1: ",1,&tiempoRespuesta1);
      report ("Peor tiempo de respuesta thread 2: ",2,&tiempoRespuesta2);
      report ("Peor tiempo de respuesta thread 3: ",3,&tiempoRespuesta3);
      report ("Peor tiempo de respuesta thread 4: ",4,&tiempoRespuesta4);
  }
  exit(0);
}
